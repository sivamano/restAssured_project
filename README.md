# Petstore API Tests

Swagger Petstore API with (RestAssured+Java+Maven+TestNg+Allure)

## Project Structure
- `src/main/java/com/petstore/api/core` – HTTP client, config loads, models
- `src/test/java/com/petstore/api/tests/pet` – Pet API test cases
- `src/test/resources` – TestCases with Defect and clarification tracker, TestNG suite, JSON schemas


## Configuration
- Base URL is selected by system property `env` and resolved via `environmentBaseUrl.yml`.
- API key is injected by `RequestSpecFactory` when available via `ApiCredentialsLoader`.

## Execution
- 'mvn clean test'    (execute test)
- 'mvn allure:report' (only for the first time for allure dependency installs)
- 'mvn allure:serve'  (to view the allure report)

## Notable Tests
- Authentication enforcement for modifying endpoints (POST/PUT/DELETE)
- Data validation for required fields and invalid values
- Uniqueness (duplicate id) negative test
- CRUD happy paths and error scenarios
- Simple concurrency cases (update, delete)
