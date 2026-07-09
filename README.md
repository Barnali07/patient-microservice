# Patient Microservice

## About the Project

This project is a simple backend microservice for managing patient information.

I developed it using Java and Spring Boot to practice how a REST API works with a database. The application allows a user to create, view, update, and delete patient records.

The patient information is stored in MongoDB.

## Technologies Used

The project uses:

* Java 22
* Spring Boot 3.3.0
* Spring Web
* Spring Data MongoDB
* MongoDB
* Maven
* JUnit 5
* MockMvc
* Docker
* Git and GitLab

## Patient Information

Each patient record contains:

* ID
* First name
* Last name
* Date of birth
* Contact number
* Email address
* Gender

The `Patient` class is mapped to the MongoDB collection named `patients`.

## Project Structure

The project is divided into four main parts.

### Model

The `Patient` class defines the information stored for each patient.

### Controller

The `PatientController` receives HTTP requests and provides the following endpoints:

| Method | Endpoint         | Purpose                    |
| ------ | ---------------- | -------------------------- |
| GET    | `/patients`      | Get all patients           |
| GET    | `/patients/{id}` | Get one patient by ID      |
| POST   | `/patients`      | Add a new patient          |
| PUT    | `/patients/{id}` | Update an existing patient |
| DELETE | `/patients/{id}` | Delete a patient           |

### Service

The `PatientService` contains the main operations of the application.

It uses the repository to:

* retrieve all patients
* retrieve one patient by ID
* save a new patient
* update an existing patient
* delete a patient

For an update request, the ID from the URL is assigned to the patient object before it is saved.

### Repository

The `PatientRepository` extends Spring Data MongoDB's `MongoRepository`.

This provides the basic database operations without writing separate database queries.

## How the Project Works

The application follows this flow:

```text
HTTP Request
     |
     v
PatientController
     |
     v
PatientService
     |
     v
PatientRepository
     |
     v
MongoDB
```

For example, when a new patient is added:

1. A `POST` request is sent to `/patients`.
2. The controller receives the patient data.
3. The controller calls the service.
4. The service calls `repository.save(patient)`.
5. MongoDB stores the patient record.
6. The saved patient is returned in the response.

## Database Configuration

The application connects to MongoDB using:

```text
mongodb://localhost:27017/patients_microservice
```

The MongoDB database name is:

```text
patients_microservice
```

The patient records are stored in the collection:

```text
patients
```

## Setup Requirements

Before running the project, install:

* Java 22
* MongoDB
* Git

Maven does not need to be installed separately because Maven Wrapper files are included.

## How to Run the Project

### 1. Clone the Repository

```bash
git clone <repository-url>
cd Patient-Microservice
```

### 2. Start MongoDB

MongoDB must be running on:

```text
localhost:27017
```

### 3. Build the Project

On Windows:

```powershell
.\mvnw.cmd clean package
```

On Linux or macOS:

```bash
./mvnw clean package
```

### 4. Start the Application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On Linux or macOS:

```bash
./mvnw spring-boot:run
```

The application will start on:

```text
http://localhost:8080
```

The main patient endpoint is:

```text
http://localhost:8080/patients
```

## Example Request

To add a patient, send a `POST` request to:

```text
http://localhost:8080/patients
```

Example JSON:

```json
{
  "firstName": "John",
  "lastName": "Doe",
  "dateOfBirth": "1990-05-12T00:00:00.000+00:00",
  "contactNumber": "1234567890",
  "emailAddress": "john.doe@example.com",
  "gender": "Male"
}
```

## Tests

The project includes integration-style API tests using JUnit 5 and MockMvc.

The tests cover:

* getting all patients
* getting a patient by ID
* adding a patient
* updating a patient
* deleting a patient

These tests load the Spring application context and use the configured MongoDB connection. Therefore, MongoDB should be running before executing the full test suite.

Some tests assume that a patient with ID `1` already exists in the database.

To run the tests:

On Windows:

```powershell
.\mvnw.cmd test
```

On Linux or macOS:

```bash
./mvnw test
```

## Docker

A Dockerfile is included for running the Spring Boot application in a container.

The Dockerfile currently covers only the application. MongoDB must be started separately.

The Dockerfile may need to be updated to match Java 22 and the final JAR file name before using it.

## Current Limitations

* MongoDB must be installed and started separately.
* Docker Compose is not included.
* Some tests depend on existing database data.
* The application currently returns `null` when a patient ID is not found instead of returning a custom error response.
* Input validation and custom exception handling are not implemented.
