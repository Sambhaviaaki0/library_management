# Library Management System (Backend)

A clean, beginner-friendly REST API backend built using Spring Boot 3, Spring Data JPA, and MySQL. It is designed to model core library operations like managing books and library members, checkout/return workflows, and showing dashboard statistics.

## Tech Stack
* **Java**: Version 17
* **Framework**: Spring Boot 3
* **ORM / Database Access**: Spring Data JPA & Hibernate
* **Validation**: Spring Validation Starter
* **Database**: MySQL
* **Build Tool**: Maven
* **Boilerplate Reduction**: Lombok

---

## Features

### 1. Book Management
* **Add Book**: Insert books with validation checks (e.g. unique ISBN).
* **Update Book**: Modify details (validating capacity against currently issued books).
* **Delete Book**: Remove a book profile.
* **View All Books**: Retrieve a full list of registered books.
* **Search Book**: Search by exact ID or partial titles.

### 2. Member Management
* **Register Member**: Add a member profile with unique email verification.
* **Update Member**: Modify details.
* **Delete Member**: Remove a member profile.
* **View All Members**: Retrieve the list of registered members.
* **Search Member**: Retrieve specific member by ID.

### 3. Book Issue & Return
* **Issue Book**: Check out a book copy to a member. Prevents loans if no available copies exist, or if the member already holds an active checkout of the same book.
* **Return Book**: Set returning timestamp and increments the available copy count of the book.

### 4. Dashboard Stats
* **Summary Metrics**: Instantly fetch total books count, active checkouts count, available copies count, and total members count.

---

## Database Schema

The database relies on a clean, normalized structure mapping relationships without Many-to-Many junctions:

* **Book**
  * `id` (PK, Auto-increment)
  * `title` (VARCHAR)
  * `author` (VARCHAR)
  * `isbn` (VARCHAR, Unique)
  * `category` (VARCHAR)
  * `totalCopies` (INT)
  * `availableCopies` (INT)
  * `createdAt` (TIMESTAMP)
  
* **Member**
  * `id` (PK, Auto-increment)
  * `name` (VARCHAR)
  * `email` (VARCHAR, Unique)
  * `phone` (VARCHAR)
  * `department` (VARCHAR)
  * `createdAt` (TIMESTAMP)

* **BookIssue**
  * `id` (PK, Auto-increment)
  * `book_id` (FK to books)
  * `member_id` (FK to members)
  * `issueDate` (DATE)
  * `dueDate` (DATE)
  * `returnDate` (DATE, Nullable)
  * `status` (VARCHAR - "ISSUED" or "RETURNED")

---

## Project Structure

```text
library-management-system/
│
├── pom.xml
├── Library_Management_System.postman_collection.json
│
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── library/
        │           ├── LibraryManagementSystemApplication.java
        │           │
        │           ├── config/
        │           │   └── AppConfig.java
        │           │
        │           ├── controller/
        │           │   ├── BookController.java
        │           │   ├── MemberController.java
        │           │   ├── BookIssueController.java
        │           │   └── DashboardController.java
        │           │
        │           ├── dto/
        │           │   ├── BookRequest.java
        │           │   ├── BookResponse.java
        │           │   ├── MemberRequest.java
        │           │   ├── MemberResponse.java
        │           │   ├── BookIssueRequest.java
        │           │   ├── BookIssueResponse.java
        │           │   └── DashboardResponse.java
        │           │
        │           ├── entity/
        │           │   ├── Book.java
        │           │   ├── Member.java
        │           │   └── BookIssue.java
        │           │
        │           ├── exception/
        │           │   ├── ResourceNotFoundException.java
        │           │   ├── BadRequestException.java
        │           │   ├── ErrorResponse.java
        │           │   └── GlobalExceptionHandler.java
        │           │
        │           ├── repository/
        │           │   ├── BookRepository.java
        │           │   ├── MemberRepository.java
        │           │   └── BookIssueRepository.java
        │           │
        │           ├── service/
        │           │   ├── BookService.java
        │           │   ├── MemberService.java
        │           │   ├── BookIssueService.java
        │           │   └── DashboardService.java
        │           │
        │           └── util/
        │               └── AppConstants.java
        │
        └── resources/
            ├── application.properties
            └── schema.sql
```

---

## API Endpoints

### Book APIs
| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/books` | Create a new book |
| `GET` | `/books` | View all books |
| `GET` | `/books/{id}` | Search book by ID |
| `GET` | `/books/title/{title}` | Search book by title |
| `PUT` | `/books/{id}` | Update book details |
| `DELETE` | `/books/{id}` | Delete book record |

### Member APIs
| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/members` | Register new member |
| `GET` | `/members` | View all members |
| `GET` | `/members/{id}` | Search member by ID |
| `PUT` | `/members/{id}` | Update member details |
| `DELETE` | `/members/{id}` | Unregister member |

### Issue & Return APIs
| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/issues` | Issue a book copy |
| `PUT` | `/issues/return/{issueId}` | Return issued book |
| `GET` | `/issues` | View loan transactions |
| `GET` | `/issues/member/{memberId}` | View loans by member |

### Dashboard API
| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/dashboard` | Retrieve statistics summary |

---

## How to Run

1. **Configure MySQL**:
   * Open your MySQL client and create a database named `library_db` (or allow Spring Boot to auto-create it as configured).
   * Update the credentials in `src/main/resources/application.properties`:
     ```properties
     spring.datasource.username=YOUR_MYSQL_USERNAME
     spring.datasource.password=YOUR_MYSQL_PASSWORD
     ```

2. **Build and Run**:
   * Run the following Maven command from the project root:
     ```bash
     mvn spring-boot:run
     ```
   * The application starts on port `8080`.

3. **Import Postman Collection**:
   * Import `Library_Management_System.postman_collection.json` into Postman to start testing API requests.
