To test with BloomRPC:
Open the .proto file, and in
AnimalService -> GetProducts

{
  "registrationNumber": 101
}
possible data points: 101, 102, 103

In ProductService -> GetRegistrationNumbers
{
  "productId": 1
}
possible data points:
1, 2, 3.

See src/main/resources/data.sql.


To test P2P:
1. Start the Stations

Open three separate terminals in the project directory.

1. mvn spring-boot:run -Dspring-boot.run.profiles=station1

2. mvn spring-boot:run -Dspring-boot.run.profiles=station2

3. mvn spring-boot:run -Dspring-boot.run.profiles=station3

Wait until all three stations have started successfully.


Station REST port gRPC port Database

Station 1 8081 9091 pro3_station1

Station 2 8082 9092 pro3_station2

Station 3 8083 9093 pro3_station3


2. Test Online P2P Communication

Register an animal through Station 1:

curl -X POST http://localhost:8081/api/animals \
-H "Content-Type: application/json" \
-d "{
    \"registrationNumber\": 401,
    \"date\": \"2026-11-30\",
    \"weight\": 450.5,
    \"origin\": \"Clarkson's Farm\"
}"

The animal should be saved in Station 1 and automatically sent to Stations 2 and 3.

Verify the databases

Open PostgreSQL:

sudo -u postgres psql

Station 1

\c pro3_station1

SELECT * FROM animal WHERE registration_number = 401;

SELECT id, destination, event_type, sent, event_id
FROM outbox
ORDER BY id DESC;

Station 2

\c pro3_station2

SELECT * FROM animal WHERE registration_number = 401;

SELECT * FROM inbox
ORDER BY received_at DESC;

Station 3

\c pro3_station3

SELECT * FROM animal WHERE registration_number = 401;

SELECT * FROM inbox
ORDER BY received_at DESC;

Expected result:

The animal exists in all three databases.

Station 1 has two outgoing events marked sent = true.

Stations 2 and 3 have recorded the received event IDs in their inbox tables.

3. Test Offline Synchronization

This test verifies that a station can continue operating while another station is unavailable.

Step 1: Stop Station 2

Go to the Station 2 terminal and press:

Ctrl + C

Leave Stations 1 and 3 running.

Step 2: Register another animal

Register an animal through Station 1:

curl -X POST http://localhost:8081/api/animals \
-H "Content-Type: application/json" \
-d "{
    \"registrationNumber\": 412,
    \"date\": \"2026-11-30\",
    \"weight\": 380.25,
    \"origin\": \"Offline Clarkson's Farm\"
}"

Station 1 should successfully register the animal even though Station 2 is offline.

Step 3: Verify the pending event

In PostgreSQL:

\c pro3_station1

SELECT id, destination, event_type, sent, event_id
FROM outbox
WHERE sent = FALSE;

Expected result:

The event addressed to Station 2 remains in the outbox.

Its sent value is false.

The event addressed to Station 3 should be marked as sent.

Step 4: Restart Station 2

In a separate terminal, run:

mvn spring-boot:run -Dspring-boot.run.profiles=station2

Wait until Station 2 has started successfully.

Station 1 automatically retries pending events every five seconds.

Step 5: Verify synchronization

In PostgreSQL:

\c pro3_station2

SELECT * FROM animal WHERE registration_number = 412;

SELECT * FROM inbox
ORDER BY received_at DESC;

Expected result:

Animal 412 exists in Station 2.

Its event ID is recorded in Station 2's inbox.

The event should now be marked as sent in Station 1's outbox.

To verify the last point:

\c pro3_station1

SELECT id, destination, event_type, sent, event_id
FROM outbox
WHERE event_type = 'ANIMAL_REGISTERED'
ORDER BY id DESC;

4. Stopping the Stations

Press Ctrl + C in each station's terminal to stop the instances.
