# Mobile Application Backend Services & Automated Testing (CS-320)

## Overview
This project implements the core back-end services for a mobile personal organizer application developed in Java, verified through a comprehensive JUnit 5 automated test suite. Rather than focusing on a user interface, the application provides the foundational business logic, in-memory data management, and input validation rules for three core features: **Contacts**, **Tasks**, and **Appointments**.

## Features & Business Rules
Each service uses an in-memory `HashMap` for $O(1)$ record lookups, enforces unique non-updatable IDs, and prevents invalid updates from corrupting stored records.

* **Contact Service (`Contact`, `ContactService`)**
  * Stores a unique ID (max 10 chars), first name (max 10 chars), last name (max 10 chars), phone number (exact 10 digits), and address (max 30 chars).
  * Supports adding unique contacts, deleting by ID, and updating name, phone, and address fields.
* **Task Service (`Task`, `TaskService`)**
  * Stores a unique ID (max 10 chars), task name (max 20 chars), and description (max 50 chars).
  * Supports adding unique tasks, deleting by ID, and updating name and description fields.
* **Appointment Service (`Appointment`, `AppointmentService`)**
  * Stores a unique ID (max 10 chars), an upcoming `java.util.Date` (cannot be in the past), and a description (max 50 chars).
  * Supports adding unique appointments and deleting by ID.

## Testing Strategy & Quality Highlights
* **109 Passing JUnit 5 Tests:** Organized with one rule per test method and descriptive naming (e.g., `testSetPhoneInvalidLeavesUnchanged`) so any failure immediately pinpoints the exact defect.
* **100% Production Code Coverage:** Achieves full instruction and branch coverage across all six production classes (`Contact`, `ContactService`, `Task`, `TaskService`, `Appointment`, `AppointmentService`).
* **Boundary Value Analysis:** Verifies exact maximum valid boundaries (10, 20, 30, and 50 characters) alongside exact off-by-one invalid inputs (11, 21, 31, and 51 characters) and null checks.
* **Defensive Programming:**
  * Uses Java reflection in unit tests to verify ID fields are `final` with no setter methods.
  * Stores and returns defensive `Date` copies (`new Date(date.getTime())`) in `Appointment` so external callers cannot mutate a validated date into the past.
  * Returns defensive copies in `ContactService.getContact` and `TaskService.getTask` to protect internal state, paired with state-preservation assertions on rejected updates.

## Repository Structure
```text
├── ContactService/
│   ├── Contact.java
│   ├── ContactService.java
│   ├── ContactTest.java
│   └── ContactServiceTest.java
├── TaskService/
│   ├── Task.java
│   ├── TaskService.java
│   ├── TaskTest.java
│   └── TaskServiceTest.java
├── AppointmentService/
│   ├── Appointment.java
│   ├── AppointmentService.java
│   ├── AppointmentTest.java
│   └── AppointmentServiceTest.java
└── ProjectTwo_SummaryAndReflections.docx
```

## How to Run the Tests
1. Clone the repository and open the project folders in **Eclipse IDE** (or IntelliJ IDEA) with **JUnit 5** configured on the build path.
2. Right-click any service project or `*Test.java` file.
3. Select **Run As > JUnit Test** (or **Coverage As > JUnit Test** to inspect line and branch coverage).

## Reflection & Key Takeaways
* **Ensuring Code Meets Requirements:** Mapping every requirement directly to isolated positive, negative, and exact boundary tests caught subtle off-by-one gaps and prevented validation logic from drifting apart by delegating constructor checks directly to setters.
* **Designing Reliable Software:** Automated unit tests alone are not a full production release gate. Even at 100% unit coverage, peer review highlighted additional hardening opportunities—such as organizing classes into explicit Java packages, adding deletion-isolation tests, and standardizing defensive copies across all getter methods.
* **Adopting a Testing Mindset:** Moving from happy-path testing to actively trying to break the code—such as testing whether external `Date` mutations could bypass validation—reinforces that quality is built continuously alongside the code, not tacked on at the end.

## Portfolio Reflection

### How can I ensure that my code, program, or software is functional and secure?
I ensure my software is both functional and secure by building automated unit tests alongside the production code and adopting a skeptical testing mindset. In this project, I wrote 109 focused JUnit 5 tests achieving 100% instruction and branch coverage across the backend services, verifying not only happy paths but also null inputs, duplicate IDs, and exact off-by-one character boundaries. To protect data integrity and prevent security or state-corruption bugs, I enforced immutable `final` ID fields (verified via Java reflection), delegated validation cleanly through setters so rejected updates leave original records intact, and returned defensive object copies so external code cannot silently mutate stored records.

### How do I interpret user needs and incorporate them into a program?
I break user and business requirements down into clear, testable rules before writing implementation code. For the mobile application backend, each requirement—such as unique non-updatable IDs, strict field length limits, exact 10-digit phone numbers, and rejecting past appointment dates—translated directly into validation logic and matching positive and negative unit tests. Mapping every requirement to its own dedicated test case ensures nothing gets overlooked and confirms the software behaves the way users expect under both normal and invalid inputs.

### How do I approach designing software?
I design software to be modular, clean, and maintainable from the start. I separate data models (`Contact`, `Task`, `Appointment`) from service logic (`ContactService`, `TaskService`, `AppointmentService`), use efficient data structures like `HashMap` for fast $O(1)$ lookups, and avoid duplicated validation logic by routing constructors through setters. Just as important, I treat testing and refactoring as core parts of the design process—using code reviews and automated test suites as a safety net so the codebase stays easy to extend without introducing regressions or technical debt.
