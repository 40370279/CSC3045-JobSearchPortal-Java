# CSC3045 Team 16

## Contents
`Tag_search_prototype/` - Prototype to demonstrate job/training course filtering functionality<br>
`backend/` - Code for the Java backend application<br>
`frontend/` - Code for the frontend web interface<br>
`jobsearch_openapi.yml` - Prototype API Specification

## Instructions for Teaching Team
The frontend web interface makes requests to the backend Spring API and therefore must be running for the frontend to function properly.

### Instructions for backend
#### Requirements
 - [Java 8](https://www.oracle.com/java/technologies/javase/javase8u211-later-archive-downloads.html)
 - [Maven](https://maven.apache.org/install.html)

#### Steps
- Clone this repository
- `cd` to the `backend/` folder
- Run `mvn clean assemble`
- Backend can now be started with `java -jar target/jobsearch-backend-0.1.jar` and is accessible from `http://localhost:8080`


### Instructions for frontend
#### Requirements
 - [Node JS](https://nodejs.org/en/download/package-manager)

#### Steps
- Clone this repository
- `cd` to the `frontend/` folder
- Run `npm install`
- Frontend can now be started with `node app.js` and is accessible from `http://localhost:4000`
