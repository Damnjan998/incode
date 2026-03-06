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
It exposes endpoints for retrieving company data from third-party services (free and premium) and verifying companies by query.
The verification service stores results in PostgreSQL and provides endpoints to retrieve past verifications.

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
    * 400 if query is blank or missing
    * 500 for internal server error
    * 503 for service unavailable (40%)
#### <i>GET</i> curl -X GET "http://localhost:8080/api/v1/companies/premium-third-party?query={}"<br>
* Response:
    * 200 with List<<i>PremiumCompanyResponseDto</i>>
    * 400 if query is blank or missing
    * 500 for internal server error
    * 503 for service unavailable (10%)

### <i>CompanyVerification Controller</i>
#### <i>GET</i> curl -X GET "http://localhost:8080/api/v1/verifications/company-verifications?verificationId={}&query={}"
* Response:
    * 200 with <i>VerificationResponse</i>
    * 400 if query is blank or verificationId is invalid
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
## Author
#### <i>Damnjan Askovic<i>
___