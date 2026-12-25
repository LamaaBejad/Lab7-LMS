# Lab 7 – Learning Management System (LMS)

A Spring Boot REST API that manages bootcamps, courses, students and certifications.
Data is stored in `ArrayList`s (virtual database).

**Tech:** Spring Web, Lombok, Validation, Model / Service / Controller layers.

## UML diagram

`LMS-UML.drawio` – open it at [draw.io](https://app.diagrams.net).

## Classes

| Class | Attributes |
| --- | --- |
| Student | id, name, email, age, gpa, bootcampId, completed |
| Bootcamp | id, name, capacity, enrolledCount, startDate |
| Course | id, title, bootcampId, hours, level |
| Certification | id, studentId, bootcampId, issueDate |

## CRUD endpoints

Each class has the same four endpoints. Replace `{class}` with `student`, `bootcamp`, `course` or `certification`.

| Method | Endpoint |
| --- | --- |
| GET | `/api/v1/{class}/get` |
| POST | `/api/v1/{class}/add` |
| PUT | `/api/v1/{class}/update/{id}` |
| DELETE | `/api/v1/{class}/delete/{id}` |

## Endpoints with logic

Each class has 4 extra endpoints, so every class has 8 endpoints in total (4 CRUD + 4 extra).

| # | Class | Method | Endpoint | Logic |
| --- | --- | --- | --- | --- |
| 1 | Student | PUT | `/api/v1/student/enroll/{studentId}/{bootcampId}` | Enrolls a student in a bootcamp. Fails if the student or bootcamp does not exist, the student is already enrolled, or the bootcamp is full. |
| 2 | Student | GET | `/api/v1/student/honour` | Honour students (GPA 4.5 or above). |
| 3 | Student | GET | `/api/v1/student/bootcamp/{bootcampId}` | Students enrolled in one bootcamp. |
| 4 | Student | PUT | `/api/v1/student/complete/{id}` | Marks a student as completed. Fails if not found, not enrolled, or already completed. |
| 5 | Bootcamp | GET | `/api/v1/bootcamp/get/{id}` | One bootcamp by id. |
| 6 | Bootcamp | GET | `/api/v1/bootcamp/available` | Bootcamps that still have free seats. |
| 7 | Bootcamp | GET | `/api/v1/bootcamp/upcoming` | Bootcamps that start after today. |
| 8 | Bootcamp | PUT | `/api/v1/bootcamp/capacity/{id}/{capacity}` | Changes the capacity. Fails if not found or the new capacity is less than enrolled students. |
| 9 | Course | GET | `/api/v1/course/bootcamp/{bootcampId}` | All courses of one bootcamp. |
| 10 | Course | GET | `/api/v1/course/level/{level}` | Courses with one level. |
| 11 | Course | GET | `/api/v1/course/hours/{hours}` | Courses with these hours or above. |
| 12 | Course | GET | `/api/v1/course/total-hours/{bootcampId}` | Total hours of all courses in one bootcamp. |
| 13 | Certification | POST | `/api/v1/certification/issue/{studentId}` | Issues a certificate. Fails if the student does not exist, is not enrolled, has not completed, or already has one. |
| 14 | Certification | GET | `/api/v1/certification/student/{studentId}` | The certificate of one student. |
| 15 | Certification | GET | `/api/v1/certification/bootcamp/{bootcampId}` | All certificates of one bootcamp. |
| 16 | Certification | GET | `/api/v1/certification/after/{date}` | Certificates issued on or after a date (yyyy-MM-dd). |

## Testing

Import `LMS-postman.json` into Postman and run the folders in order (1 to 5).
