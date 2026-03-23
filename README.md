📚 Bibliotheca — Library Management System
A full-stack Library Management System built with Java Spring Boot & Vanilla JavaScript
Manage books, members, borrowing, returns, overdue tracking and fines — all in one place.
<br/>
✨ Features • 🚀 Getting Started • 🌐 API Reference • 🗄️ Database • 📁 Project Structure
</div>

📸 Preview

Dashboard showing live stats, recent borrows, and available books with a dark luxury UI.

Show Image

(Replace this placeholder with your actual screenshot)


✨ Features
FeatureDescription📚 Book ManagementAdd, edit, delete books with multi-copy tracking👥 Member ManagementRegister Student / Faculty / Public members🔄 Borrow & ReturnIssue books with 14-day due dates, one-click return⚠️ Overdue DetectionAutomatically flags overdue books in real time💰 Fine CalculationAuto-calculates ₹2 fine per day after due date🔍 Search & FilterLive search across books, members, borrow records📊 Live DashboardStats cards, recent activity, available books📄 Pagination10 records per page across all tables🎨 Dark UIGold-accented dark theme, toast notifications, modal forms🌱 Sample Data8 books + 5 members auto-loaded on first startup

🛠️ Tech Stack
Backend

Java 17
Spring Boot 3.2.0 — REST API framework
Spring Data JPA — Database ORM
Hibernate — SQL generation
H2 Database — In-memory database (zero setup)
Bean Validation — Input validation
Maven — Dependency management

Frontend

HTML5 / CSS3 / Vanilla JavaScript — Single-file UI
Fetch API — REST API communication
Google Fonts — Playfair Display + DM Sans
No frameworks — Pure HTML/CSS/JS


🚀 Getting Started
Prerequisites
Make sure you have these installed:
ToolVersionDownloadJava JDK17+DownloadApache Maven3.8+DownloadAny BrowserLatestChrome / Firefox / Edge
Verify installations:
bashjava -version    # Should show: java version "17.x.x"
mvn -version     # Should show: Apache Maven 3.x.x

⚡ Quick Start
Step 1 — Clone the repository
bashgit clone https://github.com/your-username/library-management-system.git
cd library-management-system
Step 2 — Start the Spring Boot backend
bashcd backend
mvn spring-boot:run
You will see this in the console when it's ready:
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
Started LibraryApplication in 3.x seconds (JVM running for 4.x)
✅ Backend running at → http://localhost:8080
Step 3 — Open the frontend
bash# Simply open in your browser:
frontend/index.html
Or double-click the file in your file explorer.

⚠️ Important: Start the backend before opening the frontend.


🪟 Running in Eclipse IDE

Go to File → Import → Maven → Existing Maven Projects
Browse to the backend/ folder → click Finish
Wait for Maven to download dependencies
Right-click LibraryApplication.java → Run As → Spring Boot App
Open frontend/index.html in your browser


🌐 API Reference
Base URL: http://localhost:8080/api
📖 Books
MethodEndpointDescriptionGET/booksGet all booksGET/books/{id}Get book by IDPOST/booksAdd a new bookPUT/books/{id}Update a bookDELETE/books/{id}Delete a bookGET/books/search?keyword=Search books by title/author/ISBNGET/books/availableGet books with available copiesGET/books/statsGet total & available count
Example — Add a book:
jsonPOST /api/books
{
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "isbn": "978-0132350884",
  "category": "Programming",
  "publisher": "Prentice Hall",
  "publishedYear": 2008,
  "totalCopies": 5,
  "description": "A handbook of agile software craftsmanship"
}

👥 Members
MethodEndpointDescriptionGET/membersGet all membersGET/members/{id}Get member by IDPOST/membersRegister a new memberPUT/members/{id}Update member detailsDELETE/members/{id}Delete a memberGET/members/search?keyword=Search by name/email/phoneGET/members/statsGet total & active count
Example — Add a member:
jsonPOST /api/members
{
  "name": "Alice Johnson",
  "email": "alice@example.com",
  "phone": "9876543210",
  "address": "123 Main St, Chennai",
  "memberType": "STUDENT",
  "membershipStatus": "ACTIVE"
}

🔄 Borrows
MethodEndpointDescriptionGET/borrowsGet all borrow recordsGET/borrows/member/{id}Get borrows by memberGET/borrows/status/{status}Filter by BORROWED / RETURNED / OVERDUEGET/borrows/overdueGet all overdue recordsPOST/borrows/borrow?bookId=&memberId=Issue a book to a memberPUT/borrows/return/{id}Return a borrowed bookGET/borrows/statsGet active & overdue count

🗄️ Database
This project uses H2 In-Memory Database — no installation needed!
PropertyValueH2 Console URLhttp://localhost:8080/h2-consoleJDBC URLjdbc:h2:mem:librarydbUsernamesaPassword(leave empty)

⚠️ Data resets on every restart since it's in-memory.

Switch to MySQL (Optional)
To use MySQL for permanent data storage, update application.properties:
propertiesspring.datasource.url=jdbc:mysql://localhost:3306/librarydb?useSSL=false&serverTimezone=UTC
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
And replace H2 dependency in pom.xml with:
xml<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
</dependency>

📁 Project Structure
library-management-system/
│
├── 📁 backend/                          ← Spring Boot Application
│   ├── pom.xml                          ← Maven dependencies
│   └── src/main/
│       ├── java/com/library/
│       │   ├── LibraryApplication.java  ← Main entry point
│       │   ├── 📁 model/
│       │   │   ├── Book.java            ← Book entity
│       │   │   ├── Member.java          ← Member entity
│       │   │   └── BorrowRecord.java    ← Borrow record entity
│       │   ├── 📁 repository/
│       │   │   ├── BookRepository.java
│       │   │   ├── MemberRepository.java
│       │   │   └── BorrowRecordRepository.java
│       │   ├── 📁 service/
│       │   │   ├── BookService.java     ← Business logic
│       │   │   ├── MemberService.java
│       │   │   └── BorrowService.java
│       │   ├── 📁 controller/
│       │   │   ├── BookController.java  ← REST endpoints
│       │   │   ├── MemberController.java
│       │   │   └── BorrowController.java
│       │   └── 📁 config/
│       │       ├── CorsConfig.java      ← CORS configuration
│       │       └── DataInitializer.java ← Sample data loader
│       └── resources/
│           └── application.properties  ← App configuration
│
├── 📁 frontend/
│   └── index.html                       ← Complete UI (single file)
│
└── README.md

🧪 Sample Data
On first startup, the app automatically loads:
8 Books:

Clean Code — Robert C. Martin
The Pragmatic Programmer — Andrew Hunt
Design Patterns — Gang of Four
Introduction to Algorithms — Thomas Cormen
The Great Gatsby — F. Scott Fitzgerald
To Kill a Mockingbird — Harper Lee
1984 — George Orwell
Sapiens — Yuval Noah Harari

5 Members:

Alice Johnson (Student — Active)
Bob Smith (Faculty — Active)
Carol White (Student — Active)
David Brown (Public — Active)
Eve Davis (Student — Inactive)


🐛 Troubleshooting
ProblemSolutionPort 8080 already in useAdd server.port=8081 in application.properties and update const API in index.htmlNo data showing in frontendMake sure Spring Boot backend is running firstMaven dependencies not downloadingRight-click project → Maven → Update Project → Force UpdateJava version error in EclipseWindow → Preferences → Java → Installed JREs → Add JDK 17Members table not renderingEnsure you are using the latest index.html with formatDate() fix


👨‍💻 Author
MK (Madhankumar R)

🎓 B.Sc. Computer Science — Madras University
💼 Aspiring Java Developer
🌱 Currently learning: Java, Spring Boot, Full-Stack Development


<div align="center">
⭐ If you found this project helpful, please give it a star! ⭐
Built with ❤️ using Java Spring Boot
</div>
