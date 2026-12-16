# Academic Consultation App

Android application for academic consultation between students and lecturers.
Final Examination, Mobile Application Development.

## Features

**Student**
- Register and login
- Add an academic consultation
- Read the lecturer's feedback and approval status

**Lecturer**
- Register and login
- View the list of students
- Read consultation details
- Give feedback, then approve or reject

**Reminder**
- A warning appears when the student has no consultation record in the current semester
  (Ganjil: August to January, Genap: February to July)

## Tech Stack
- Java
- XML layouts
- SQLite

## Project Structure
| File | Purpose |
|---|---|
| `DatabaseHelper.java` | SQLite tables and queries |
| `MainActivity.java` | Login |
| `RegisterActivity.java` | Register student or lecturer |
| `StudentActivity.java` | Add consultation, read feedback, warning |
| `LecturerActivity.java` | Student list and consultation list |
| `DetailActivity.java` | Consultation detail, feedback, approval |

## Database
- `users`: id, name, username, password, role
- `consultations`: id, student_id, topic, description, date, semester, status, feedback

## How to Run
1. Clone this repository
2. Open the folder in Android Studio and wait for Gradle sync
3. Run on an emulator or Android phone (minimum SDK 24)
4. Register a student and a lecturer account, then login
