# Videogames REST API & Client

## About The Project
This is a Full-Stack application built to practice backend development, database integration, and client-server communication. It features a RESTful API built with Java and Spring Boot that manages a videogame catalog, connected to a PostgreSQL database. It also includes a Python client to test the endpoints and handle JSON data.

## Built With (Tech Stack)
* **Backend:** Java, Spring Boot, Hibernate / Spring Data JPA
* **Database:** PostgreSQL
* **Client:** Python (Requests library)
* **Tools:** Maven, Git, IntelliJ IDEA

## Features
* Complete setup of a Spring Boot backend.
* REST API endpoints to read (`GET`) and create (`POST`) videogame entries.
* Automatic database mapping using Hibernate (ORM).
* A dedicated Python script that sends HTTP requests to the local server and formats the JSON responses.

## How to Run It
1. Clone the repository: `git clone https://github.com/gioincoronato/TESTspringboot.git`
2. Configure your local PostgreSQL database in the `application.properties` file.
3. Run the Spring Boot application via your IDE or Maven (`./mvnw spring-boot:run`).
4. Activate your Python virtual environment and run the client script: `python client.py`.

## What I Learned
Through this project, I deepened my understanding of how a backend architecture works from end to end. I also gained hands-on experience using Git and the GitHub CLI entirely from the terminal.
