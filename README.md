# Expense-Tracker – Personal Expense Tracker

Expense-Tracker is a simple personal expense tracking web application built using Java and Spring Boot. It helps users manage their daily income and expenses, monitor their spending, and keep track of their overall balance through a clean and user-friendly dashboard.

## Features

- **Dashboard:** View total income, total expenses, and current balance.
- **Add Transactions:** Record income and expenses.
- **Edit Transactions:** Update existing transaction details.
- **Delete Transactions:** Remove transactions when no longer needed.
- **Transaction Categories:** Organize transactions by category.
- **Date Tracking:** Store and view transaction dates.
- **Data Storage:** Save transaction records locally in a JSON file.
- **Form Validation:** Prevent invalid transaction entries.

## Technologies Used

- **Java 25** – Core programming language
- **Spring Boot 3.5.7** – Backend framework
- **Spring MVC** – Handles web requests and application flow
- **Thymeleaf** – Dynamic HTML templates
- **HTML5 & CSS3** – Frontend structure and styling
- **Jackson** – JSON data processing
- **Maven** – Project build and dependency management

## Project Structure

```text
expensetracker/
├── src/
│   └── main/
│       ├── java/com/expensetracker/
│       │   ├── controller/
│       │   ├── entity/
│       │   ├── service/
│       │   └── ExpensetrackerApplication.java
│       └── resources/
│           ├── static/css/
│           ├── templates/
│           └── application.properties
├── data/
│   └── transactions.json
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## How to Run the Project

### Prerequisites

- Java JDK 25 or compatible Java version
- Git
- Internet connection for the initial Maven dependency download

### Steps

1. Clone the repository:

   ```bash
   git clone https://github.com/Chetanya151/Expense-Tracker.git
   ```

2. Open the project folder:

   ```bash
   cd Expense-Tracker
   ```

3. Run the application on Windows:

   ```bash
   mvnw.cmd spring-boot:run
   ```

4. Open your browser and visit:

   ```text
   http://localhost:8080
   ```

## Data Storage

Expense-Tracker currently uses a local JSON file (`data/transactions.json`) to store transaction records.

The data file is created automatically when the application runs for the first time.

**Note:** This project currently uses local file-based storage and is intended as a beginner-friendly learning project. It does not yet include multi-user authentication or database integration.

## Future Improvements

- Monthly and yearly expense reports
- Interactive charts and visual analytics
- Search and filter transactions
- User authentication and registration
- Database integration using MySQL
- Responsive UI improvements
- Cloud deployment

## Learning Outcomes

Through this project, I explored:

- Object-Oriented Programming in Java
- Spring Boot application development
- MVC architecture
- REST and web request handling concepts
- Form validation
- JSON file handling
- Maven dependency management
- Git and GitHub version control

---

**Expense-Tracker** – Take control of your money, one transaction at a time.