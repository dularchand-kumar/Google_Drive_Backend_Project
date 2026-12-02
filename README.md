# Google_Drive_Backend_Project
A file management backend application built using Java, Spring Boot, Spring Data JPA, Hibernate, and MySQL with REST APIs for file upload, download, listing, and deletion.

## Project Overview
The Google Drive Backend System is a file management application developed using Java and Spring Boot. It provides REST APIs to upload, download, list, and delete files. It also stores file metadata in a MySQL database.

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- REST APIs
- Maven
- Postman

## Features
- **File Upload:** Upload files using MultipartFile.
- **File Download:** Download files using their unique ID.
- **File Listing:** Retrieve files from a particular folder.
- **File Deletion:** Delete files from local storage and the database.
- **File Metadata:** Store filename, file path, size, type, and creation date.
- **Folder Management:** Associate files with folders using parentFolderId.
- **Unique File Naming:** Generate unique filenames using UUID to avoid overwriting files with the same name.

## Project Structure

```text
src/main/java
    └── com.example.drive
        ├── controller
        │   └── FileController.java
        ├── service
        │   └── FileServiceStorage.java
        ├── repository
        │   └── FileRepository.java
        ├── entity
        │   └── FileEntity.java
        └── DriveBeApplication.java
```

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/files/upload | Upload a file |
| GET | /api/files/list | List files |
| GET | /api/files/download/{id} | Download a file |
| DELETE | /api/files/delete/{id} | Delete a file |

## Database Configuration

Configure your MySQL database in `application.properties`.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/drive_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

file.upload-dir=uploads
```

Replace the database name and credentials with your own configuration.

## How to Run the Project

1. Clone the repository.
2. Open the project in Eclipse or Spring Tool Suite.
3. Configure your MySQL database.
4. Update `application.properties`.
5. Run the Spring Boot application.
6. Test the REST APIs using Postman.

## Learning Outcomes

- Understanding Spring Boot application development.
- Creating RESTful APIs.
- Handling file uploads and downloads.
- Database integration using Spring Data JPA.
- Implementing layered architecture.
- Testing APIs using Postman.



