🚀 Bloom Filter Microservice (Spring Boot + RedisBloom + Jedis)

A simple and high-performance Bloom Filter API built using:

Spring Boot 3

RedisBloom module (via Docker)

Jedis (raw command execution)

Maven

Docker Desktop (RedisBloom container)

This project demonstrates how to implement a probabilistic membership filter using RedisBloom to prevent duplicate records, detect spam, block repeated signups, etc.

🧠 What This Project Does

✔ Creates a Bloom filter in Redis using:

BF.RESERVE email-filter 0.01 1000000


✔ Provides REST APIs to:

Add a value to the Bloom filter

Check if a value might exist

✔ Uses Jedis with raw Redis module commands, avoiding all RedisBloom Java libraries (which caused dependency errors).

✔ Runs RedisBloom as a Docker container.

🧩 Project Components
Component	Purpose
Spring Boot	REST API layer
RedisBloom (Docker)	Stores Bloom Filter
Jedis	Raw Redis command execution (BF.ADD, BF.EXISTS, BF.RESERVE)
Controller	Exposes API endpoints
Service	Executes Bloom commands in Redis
Docker CLI + redis-cli	For debugging & verification
🏗 Architecture Overview
+-------------------------+
|  Spring Boot (REST API) |
+-------------------------+
|
v
+-------------------------+
| BloomFilterService      |
| (Uses Jedis, custom BF  |
|  commands enum)         |
+-------------------------+
|
v
+-------------------------+
| RedisBloom (Docker)     |
| BF.ADD / BF.EXISTS      |
| BF.RESERVE              |
+-------------------------+

🛠 Prerequisites

Java 21

Maven

Docker Desktop

Internet

RedisBloom Docker image

🐳 Start RedisBloom in Docker

Run:

docker run -p 6379:6379 --name redis-bloom redislabs/rebloom


Verify module is loaded:

docker exec -it redis-bloom redis-cli MODULE LIST


Output should include:

"name" "bf"

📦 Project Setup

Clone or open your project, then run:

mvn clean install
mvn spring-boot:run


API runs on:

http://localhost:8080

📄 API Endpoints
✅ Add value to the Bloom Filter
POST /bloom/add/{value}


Example:

curl -X POST http://localhost:8080/bloom/add/hello


Response:

Added

✅ Check if value might exist
GET /bloom/check/{value}


Example:

curl http://localhost:8080/bloom/check/hello


Response:

Might exist


If not present:

Definitely not

🧪 Check from Redis directly

Open CLI:

docker exec -it redis-bloom redis-cli


Check:

BF.EXISTS email-filter hello


Bloom Filter info:

BF.INFO email-filter

📁 Folder Structure
bloomfilter/
├─ src/
│   ├─ main/java/com/jp/bloomfilter/
│   │   ├─ controller/
│   │   │   └─ BloomController.java
│   │   ├─ service/
│   │   │   ├─ BloomFilterService.java
│   │   │   └─ BFCommand.java
│   │   └─ config/
│   │       └─ RedisConfig.java
│   └─ resources/
│       └─ application.properties
└─ pom.xml

🧩 How Bloom Filter Works (Short Explanation)

A Bloom filter is a space-efficient probabilistic data structure that tells you:

“This value is definitely not present”

“This value might be present”

Perfect for:

Email signup deduplication

Spam detection

Caching layers

Fraud prevention

Duplicate transaction guard

🎯 Why We Used Jedis Instead of Spring Data Redis?

Spring Data Redis does NOT support custom Redis module commands like BF.ADD or BF.EXISTS.

Jedis supports raw commands via:

jedis.sendCommand(BFCommand.ADD, ...);


This is the most reliable and cleanest integration.