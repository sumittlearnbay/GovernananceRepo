# Enterprise Governance & Audit Hub

## Project Description

The Enterprise Governance & Audit Hub is a techno-functional audit and governance dashboard that provides visibility into enterprise environments. This Proof of Concept (PoC) demonstrates key concepts in audit reporting, Azure ecosystem integration, Active Directory visibility, Windows system inventory collection, and enterprise application governance. It is designed to look and feel like a real consulting or internal enterprise governance platform.

**This is NOT a hacking, penetration testing, exploit, or offensive security tool.** The project is positioned as governance, compliance, inventory, reporting, and audit-support tooling.

## Tech Stack

**Backend:**
* Java 17
* Spring Boot
* Spring Security
* Spring Data JPA
* PostgreSQL
* REST APIs
* Scheduler support
* JWT authentication

**Frontend:**
* React
* Tailwind CSS
* Responsive enterprise dashboard UI
* Charts and analytics widgets

**Infrastructure:**
* Docker
* Windows compatible
* Azure-ready configuration
* PowerShell integration support

## Main Modules

1.  **Windows System Audit Module:** Collects installed software, running services, CPU/RAM usage, local user/group inventory, and parses Windows event log samples.
2.  **Active Directory Governance Module:** Provides AD user inventory, group mapping, last login visibility, and a disabled accounts report (using mock data).
3.  **Azure Governance Module:** Offers an Azure resource inventory, VM inventory dashboard, and subscription cost dashboard (using mock data).
4.  **Enterprise Applications Governance Module:** Manages an enterprise app inventory, application owner tracking, and audit status tracking.
5.  **Governance Dashboard:** An executive dashboard with a security posture summary, resource usage analytics, and compliance scores.
6.  **Audit Reporting Module:** (Placeholder) For generating PDF reports and CSV exports.
7.  **Role-Based Access:** Implemented with JWT authentication and role-based access control.

## Architecture

The project follows a layered architecture:

```
+-------------------+      +-------------------+      +-------------------+
|      Frontend     | <--> |      Backend      | <--> |     Database      |
| (React, Tailwind) |      |  (Spring Boot)    |      |   (PostgreSQL)    |
+-------------------+      +-------------------+      +-------------------+
        |                          |
        |                          |
        +--------------------------+
        |
+-------------------+
|   PowerShell      |
|     Scripts       |
+-------------------+
```

### Backend Architecture

*   **Controller Layer:** Exposes REST endpoints.
*   **Service Layer:** Contains business logic.
*   **Repository Layer:** Interacts with the database using Spring Data JPA.
*   **Domain Layer:** Defines the data model.
*   **Config Layer:** Manages security, JWT, and other configurations.
*   **DTO Pattern:** Used for data transfer between layers.
*   **Global Exception Handling:** Provides consistent error responses.

## Database Schema

*   `users`: Stores user credentials and roles.
*   `audit_logs`: Logs user actions.
*   `applications`: Stores enterprise application inventory.
*   `azure_resources`: Stores Azure resource inventory.
*   `governance_findings`: Stores governance and audit findings.
*   `compliance_reports`: Stores generated compliance reports.
*   `system_inventory`: Stores Windows system inventory data.
*   `access_reviews`: Stores access review information.
*   `ad_users`: Stores Active Directory user information.

## Getting Started

### Prerequisites

*   Docker
*   Docker Compose

### Running the Application

1.  Clone the repository.
2.  From the root directory, run:
    ```bash
    docker-compose up --build
    ```
3.  The frontend will be available at `http://localhost:3000`.
4.  The backend will be available at `http://localhost:8080`.
5.  The Swagger UI will be available at `http://localhost:8080/swagger-ui.html`.

### Default Credentials

*   **Admin:** `admin` / `admin`
*   **Auditor:** `auditor` / `auditor`

## API Documentation

API documentation is available via Swagger/OpenAPI at `http://localhost:8080/swagger-ui.html` when the application is running.

## Folder Structure

```
.
├── backend
│   ├── src
│   │   └── main
│   │       ├── java/com/enterprisegovernance/hub
│   │       │   ├── config
│   │       │   ├── controller
│   │       │   ├── domain
│   │       │   ├── exception
│   │       │   ├── repository
│   │       │   ├── scheduler
│   │       │   └── service
│   │       └── resources
│   └── pom.xml
├── frontend
│   ├── public
│   ├── src
│   │   ├── components
│   │   └── ...
│   └── package.json
├── scripts
│   └── ... (PowerShell scripts)
├── docker-compose.yml
└── README.md
```

## Resume-Ready Project Description

**Enterprise Governance & Audit Hub**

*   Developed a full-stack enterprise governance and audit platform PoC using Java Spring Boot and React.
*   Implemented a modular architecture with modules for Windows System Audit, Active Directory Governance, Azure Governance, and Enterprise Application Governance.
*   Designed and built a RESTful API with Spring Boot, secured with JWT authentication and role-based access control.
*   Created a responsive frontend with React and Tailwind CSS, featuring a dashboard with charts and data visualizations.
*   Integrated PowerShell scripts for collecting Windows system inventory data, executed securely from the backend.
*   Utilized Docker and Docker Compose for containerization and easy deployment.
*   Followed enterprise coding standards, including a layered architecture, DTO pattern, and global exception handling.
```