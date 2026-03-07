# <i>Company Verification API</i>

___

## <u>GitHub repository</u>

* [Company Verification API on GitHub](https://github.com/Damnjan998/incode)

___

## <u>Technologies</u>

* [Java 21]()
* [PostgreSQL]()
* [Spring Boot]()
* [Spring Web]()
* [Spring Data JPA]()
* [Flyway]()
* [JUnit5]()
* [Testcontainers]()
* [Docker & Docker Compose]()

___

## <u>Introduction</u>

This project is a backend API built with Spring Boot.
It exposes endpoints for retrieving company data from third-party services (free and premium) and
verifying companies by query.
The verification service stores results in PostgreSQL and provides endpoints to retrieve past
verifications.

The project uses:

* PostgreSQL for persistence.
* Flyway for database migrations.
* Docker for containerization and easy setup.
* Testcontainers for integration tests with isolated database environments.
* Swagger / OpenAPI for API documentation.

___

## <u>CURL Commands</u>

### <i>Company Controller</i>

#### <i>GET</i> curl -X GET "http://localhost:8080/api/v1/companies/free-third-party?query={}"<br>

* Response:
    * 200 with List<<i>FreeCompanyResponseDto</i>>
    * 400 if query is missing or invalid size (min 2, max 100)
    * 500 for internal server error
    * 503 for service unavailable (40%)

#### <i>GET</i> curl -X GET "http://localhost:8080/api/v1/companies/premium-third-party?query={}"<br>

* Response:
    * 200 with List<<i>PremiumCompanyResponseDto</i>>
    * 400  if query is missing or invalid size (min 2, max 100)
    * 500 for internal server error
    * 503 for service unavailable (10%)

### <i>CompanyVerification Controller</i>

#### <i>GET</i> curl -X GET "http://localhost:8080/api/v1/verifications/company-verifications?verificationId={}&query={}"

* Response:
    * 200 with <i>VerificationResponse</i>
    * 400 if query is invalid size (min 2, max 100) or verificationId is invalid
    * 500 for internal server error

#### <i>GET</i> curl -X GET "http://localhost:8080/api/v1/verifications/verification/{verificationId}"

* Response:
    * 200 with <i>VerificationResponse</i>
    * 404 if no verification exists with that ID
    * 500 for internal server error

___

## <u>Docker and Docker Compose</u>

### To run app you need to execute following command

<i>docker compose up</i>

### To stop app execute following command

<i>docker compose down</i>
___

## <u>Database credentials</u>

### <u>Postgres credentials</u>

<i>POSTGRES_USER</i>: verification_user <br>
<i>POSTGRES_PASSWORD</i>: verification_pass <br>
<i>POSTGRES_DB</i>: verification_db <br>
<i>HOST_NAME/ADDRESS</i>: db

### <u>PgAdmin credentials</u>

<i>username</i>: admin@verification.com <br>
<i>password</i>: admin

## <u>Swagger documentation</u>

Swagger documentation is on [http://localhost:8080/swagger-ui/index.html]()
___

## <u>Considerations and Future improvements</u>

* This task has a potential to be implemented using 2 separate Microservices.

### Asynchronous verification using Long Running Operation (LRO)

* I would consider this flow as `LRO` (`Long Running Operation`), because we can have huge
  number of companies and search might take a lot of time. As such, I would
  use some kind of event tool (For example: `Kafka`) where these 2
  Microservices would communicate over 2 topics (`Free` and `Premium`).

Currently, verification is executed synchronously. Instead, the process could be redesigned so that
the verification request triggers asynchronous processing through events.

### Flow

1. The **verify endpoint** would initiate the verification process by publishing a **FREE event**
   and storing a new record in the `verifications` table with status **IN_PROGRESS**.

2. A **consumer** would process the FREE event and attempt to execute the free company search.

3. Depending on the result:

#### If the FREE search fails (exception):

- A new record would be stored in the `verification_operations` table for the given `verificationId`
  with:
    - `source`: **FREE**
    - `status`: **FAILED**
- A **PREMIUM event** would be published for further processing.

#### If the FREE search succeeds:

- A new record would be stored in the `verification_operations` table with:
    - `source`: **FREE**
    - `status`: **SUCCESS**
    - search result
- The `verifications` table would be updated and the status set to **DONE**.

4. If the FREE step failed, the **PREMIUM event** would be consumed and processed.

5. Depending on the PREMIUM result:

#### If the PREMIUM search fails:

- A record would be stored in `verification_operations` with:
    - `source`: **PREMIUM**
    - `status`: **FAILED**
- The `verifications` table would be updated with status **FAILED**.

#### If the PREMIUM search succeeds:

- A record would be stored in `verification_operations` with:
    - `source`: **PREMIUM**
    - `status`: **SUCCESS**
    - search result
- The `verifications` table would be updated with status **DONE**.

### Client interaction

The client could use the same verification endpoint to **poll the operation status**.

Possible responses would be:

- **IN_PROGRESS** – verification is still being processed.
- **DONE** – verification finished successfully and the search result is returned.
- **FAILED** – verification could not be completed due to errors in both FREE and PREMIUM searches.

### Benefits

This approach would provide:

- better **scalability**
- improved **resilience to third-party failures**
- clearer **tracking of verification operations**
- support for **asynchronous processing**

___

## Author

#### <i>Damnjan Askovic<i>

___