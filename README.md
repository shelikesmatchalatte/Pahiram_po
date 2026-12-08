<p align="center">
  <img src="images/pahiram-po-banner.png" alt="Pahiram Po! Banner" width="600">
</p>

<h1 align="center">Pahiram po!: An Integrated University Resource Borrowing and Real-Time Inventory Platform</h1>

<p align="center">
  <strong>OOP 101 – Object-Oriented Programming</strong><br>
  Information Technology Department • Section IT 2107 • Team 14 (<em>Karinderya Baddies</em>)<br>
  1st Semester, AY 2026–2027 • Instructor: Ms. Fatima Marie P. Agdon, MSCS
</p>

---

## Project Overview
In a university setting, students, faculty, and student organizations frequently require tools, equipment, and facilities for academic presentations, laboratory work, university events, and organizational activities. Borrowing resources across departments (such as the Property Office, IT Department, Dean's Offices, and student organization custodians) often relies on manual, paper-based requisitions that lead to double bookings, unnecessary trips, and limited visibility into item availability.

**Pahiram po!** is a Java-based object-oriented application that centralizes campus-wide equipment inventory and automates the borrowing and reservation workflow with real-time availability tracking.

---

## Objectives

### General Objective
To develop an object-oriented Java application that centralizes campus-wide equipment inventory and automates the reservation process, providing real-time visibility and seamless borrowing across all departments and student organizations.

### Specific Objectives
- Provide a catalog of university equipment and resources with their availability status.
- Allow users to submit requests for borrowing available equipment and resources.
- Provide an approval process for borrowing requests.
- Display the availability of equipment through a calendar or schedule.
- Keep records of borrowing history, late returns, damaged items, and lost items.
- Help reduce the time spent checking whether an equipment or resource is available.

---

## Target Users & Features

### Target Users
| Target User | How They Will Use the System |
|---|---|
| **Students** | Check available equipment/resources, submit borrowing requests, view request status, and check their borrowing history. |
| **Staff and Faculty** | Check equipment availability, submit borrowing requests, monitor request status, and view their borrowing records. |

### Proposed Features
- **Role-Based Authentication and User Profiles:** Separate access rights and custom dashboards for Borrowers (Students/Faculty) and Resource Custodians (Department Admins/Org Officers), including profile management, borrowing limits, and eligibility status.
- **Integrated Campus Inventory Catalog:** Searchable directory of campus assets by resource type and owner department/organization with real-time status badges (`Available`, `Reserved`, `Borrowed`, or `Under Maintenance`).
- **Digital Reservation Request Form:** Online request submission with requested quantity, scheduled pick-up and return timestamps, and purpose.
- **Overdue Tracking and Penalty Simulator:** Flags unreturned items past their deadline and calculates simulated late fines and penalties.
- **Penalty Tracker and Audit History Logs:** Live monitoring of borrowed items and historical logs for tracking, accountability, and asset condition records.

---

## Java & OOP Concepts

| OOP Concept | How It Will Be Used |
|---|---|
| **Classes and Objects** | Classes represent users, equipment, borrowing requests, and borrowing records; objects represent actual users and items in the system. |
| **Methods** | Used for adding equipment, checking availability, submitting/approving requests, and recording returns. |
| **Encapsulation** | User details, equipment status, and borrowing records are kept inside their respective classes and accessed through methods. |
| **Inheritance** | A general `User` class serves as a parent class for `Student` and `StaffFaculty` classes. |
| **Polymorphism** | `Student` and `StaffFaculty` objects use shared user methods while performing actions suited to their role. |
| **Abstraction** | Hides internal processing of borrowing and approval workflows while exposing clear actions to users. |
| **Exception Handling** | Handles invalid inputs, unavailable equipment, and incorrect borrowing information. |
| **Arrays / Data Handling** | Stores and manages users, equipment, borrowing requests, and records. |

### Proposed Classes
| Class | Purpose | Main Attributes | Main Methods |
|---|---|---|---|
| `User` | Represents a person who uses the system | `userID`, `name`, `userType` | `login()`, `viewProfile()` |
| `Equipment` | Represents equipment or resources available for borrowing | `equipmentID`, `name`, `category`, `status` | `checkAvailability()`, `updateStatus()` |
| `BorrowingRequest` | Represents a user's request to borrow an item | `requestID`, `userID`, `equipmentID`, `date`, `status` | `submitRequest()`, `approveRequest()`, `rejectRequest()` |
| `BorrowingRecord` | Keeps records of borrowed and returned items | `recordID`, `userID`, `equipmentID`, `borrowDate`, `returnDate`, `condition` | `recordReturn()`, `checkLateReturn()` |
| `Database` | Acts as the in-memory data store and/or business logic layer | `users`, `equipmentList` / `inventory`, `requestList` / `requests`, `recordList` / `records`, `currentUser` | `initializeData()`, `findUser()`, `findEquipmentByID()`, `addRequest()`, `addRecord()` |
| `PahiramPoUI` | Provides the Swing graphical interface | UI panels, `JTable`, `DefaultTableModel`, form inputs, `currentUser` | `buildLoginScreen()`, `buildMainScreen()`, `refreshAllTables()`, `processReturn()` |

---

## Program Flow
1. Start & Main Menu
2. Select User Type
3. View Equipment/Resource Catalog
4. Check Availability
5. Select Equipment/Resource
6. Enter Borrowing Information & Validate Information
7. Submit Borrowing Request
8. Adviser/Professor Endorsement & Property Office Approval
9. Display Request Status
10. Record Borrowing/Return & Update Equipment Availability
11. Return to Main Menu / Exit

---

## Screenshots & UI Preview

<p align="center">
  <img src="images/login-screen.png" alt="Login Screen" width="500"><br>
  <em>Login Screen (Borrower / Admin & Custodian)</em>
</p>

<p align="center">
  <img src="images/custodian-dashboard.png" alt="Custodian Dashboard" width="500"><br>
  <em>Admin / Custodian Dashboard</em>
</p>

<p align="center">
  <img src="images/student-dashboard.png" alt="Student Request Dashboard" width="500"><br>
  <em>Student Borrowing Request & Inventory View</em>
</p>

---

## Team Members & Responsibilities

| No. | SR-Code | Name | GitHub Username | Assigned Role / Tasks |
|---|---|---|---|---|
| 1 | `25-00248` | Amador, Princess Joy P. | `@PrincessAlizacat` | UI/UX Developer (design and UI) |
| 2 | `25-06905` | Omega, John Carl A. | `@iluvmgycarl` | Inventory & Documentation (database and documentation) |
| 3 | `25-01859` | Taganna, Phia Theresia C. | `@shelikesmatchalatte` | Core Backend, Data Manager & OOP Developer (system code) |

---

## Development Schedule

| Week | Activity | Expected Output |
|---|---|---|
| **Week 1** | Planning and requirements | Project proposal |
| **Week 2** | System and class design | Class/UML diagram |
| **Week 3** | Initial coding | Basic classes |
| **Weeks 4–5** | Feature development | Working features |
| **Week 6** | OOP implementation | Completed OOP features |
| **Week 7** | Testing and debugging | Tested application |
| **Week 8** | Documentation and presentation | Final project |

---

## Expected Output & Limitations

### Expected Output
A functional Java application that enables students, staff, and faculty to check resource availability, submit borrowing requests, monitor request status, and record borrowing and return transactions while demonstrating core Java and OOP principles.

### Project Limitations
- Limited to a Java-based application.
- Does **not** include online payment, real-time notifications, biometric authentication, or integration with existing university systems.
- Approval workflows are simulated within the application, and user/equipment data relies on records entered or stored in the system.

### Running the Project
```bash
javac Main.java
java Main
