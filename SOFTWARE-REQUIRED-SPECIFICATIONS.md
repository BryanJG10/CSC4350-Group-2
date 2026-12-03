# Dining Hall Review App
# Software Requirements Specification

## Introduction
### Purpose
This Software Requirements Specification (SRS) defines the purpose, scope, users, functional requirements, non-functional requirements, interfaces, data requirements, architecture, and technology decisions for our Dining Hall Review App. The document establishes a shared baseline for the team before and during implementation, so it is subject to change.
### Scope
Dining Hall Review is a web application for GSU students on meal plans to view and submit peer ratings and reviews for stations and menu items at Patton Dining Hall, Piedmont Central Dining Hall, and Piedmont North Dining Hall. The system supports search and filtering by dining hall, station, menu item, meal period, rating, and dietary/allergen information. PantherDining staff can use structured feedback and aggregate trends to identify items or stations that may need attention.
### Definitions, Acronyms, Abbreviations
| **Term** | **Definition** |
|----------|----------------|
| SRS | Software Requirements Specification |
| GSU | Georgia State University |
| PantherDining | The GSU dining operation represented by the system's staff/admin role |
| Dining Hall | Patton, Piedmont Central, or Piedmont North |
| Station | A specific food service station within a dining hall |
| Menu Item | An individual food item offered by a dining station |
| Review | A student-submitted written review and rating associated with a menu item/visit |
| Dietary/Allergen Tag | A structured tag used to support dietary and allergen filtering |
### References
This SRS organized guide is based off the provided SRS 4.0 example and the jelvix blog for listing functional and non-fuctional requirements. The provided SRS example uses sections for introduction, overall description, specific requirements, functionality, usability, reliability/availability, performance, security, supportability, design constraints, interfaces, licensing, notices, standards, and supporting information

## Overall Description
Dining Hall Review is a web-based review and discovery app layered around GSU dining information. Unlike a menu-publishing system that primarily tells students what is being served, this application adds student-generated ratings, reviews, structured feedback tags, saved items, and heads-up notifications.
### User Needs
*   Students need current peer feedback before choosing where to eat.
*   Students need station- and item-level information instead of only dining-hall-level information.
*   Students with dietary or allergen concerns need searchable and filterable structured tags.
*   PantherDining staff need organized feedback by dining hall, station, and item.
*   PantherDining staff need aggregate rating history and trends that are easier to act on than scattered comments.
### User Roles
| **Role** | **Responsibility** |
|----------|--------------------|
| GSU Student | Browses dining information, searches/filters items, reads and submits reviews |
### Assumptions and Dependencies
*   Users can access the application through a modern web browser.
*   The three target dining halls are Patton, Piedmont Central, and Piedmont North.
*   Each dining hall's weekly schedule must be stored as JSON in PostgreSQL, and each menu item must have start and end availability times for the heads-up feature to determine when it is scheduled to be available.
### Design Constraints
The project is a web application and should be implementable within the team's course-project schedule.

The PostgreSQL relational model must support halls, stations, menu items, users, reviews, and dietary/allergen tags. Each dining hall's weekly schedule shall be stored as JSON, with its structure defined and interpreted by the application. Each menu item shall include start and end availability time fields.

The team must maintain clear separation between frontend, backend, database, and testing responsibilities. Database connection credentials for shared development shall be distributed to authorized team members through the team's Doppler secret-management project and shall not be committed into source control.

Features requiring unavailable external systems, such as verified meal-swipe transactions, should be treated as future enhancements unless an approved integration is provided.

## System Features and Functional Requirements
The following requirements are written as testable 'shall' statements. They describe what the system must do rather than prescribing implementation details, consistent with the distinction between functional and non-functional requirements, including future implementation
### Account and Authentication
FR-01: The system shall allow a student to create or access an authorized account.

FR-02: The system shall authenticate users before allowing account-specific actions.

FR-03: The system shall allow authenticated users to view and update their profile information.

FR-04: The system shall distinguish Student and PantherDining Staff/Admin permissions.
### Dining Hall, Station, and Menu Browsing
FR-05: The system shall display the three supported dining halls.

FR-06: The system shall display stations associated with each dining hall.

FR-07: The system shall display menu items associated with each station and meal period.

FR-08: The system shall display available rating, review, dietary/allergen, and availability information for a selected item.

FR-09: The system shall allow students to navigate from a dining hall to its stations and menu items.
### Search and Filtering
FR-10: The system shall allow users to search for menu items.

FR-11: The system shall allow users to filter results by dining hall.

FR-12: The system shall allow users to filter results by station.

FR-13: The system shall allow users to filter results by meal period.

FR-14: The system shall allow users to filter results by rating.

FR-15: The system shall allow users to filter results by dietary/allergen tags.

FR-16: The system shall display an appropriate message when no matching results are found.
### Ratings and Reviews
FR-17: The system shall allow an authenticated student to submit a rating for an eligible menu item.

FR-18: The system shall allow an authenticated student to submit a written review.

FR-19: The system shall allow students to associate supported structured tags with a review.

FR-20: The system shall display aggregate ratings for menu items and stations.

FR-21: The system shall display review history for a selected menu item.

FR-22: The system shall allow a student to edit or delete their own review subject to system rules.

FR-23: The system shall prevent duplicate reviews for the same user/item/visit when visit-level review tracking is enabled.

FR-24: The system shall provide mechanisms for detecting or limiting spam and abusive submissions.
### Saved Items and Heads-Up Notifications
FR-25: The system shall allow a student to save a menu item as a favorite.

FR-26: The system shall allow a student to save a favorite meal or meal combination when supported by the data model.

FR-27: The system shall allow a student to remove a saved item or meal.

FR-28: The system shall allow a student to enable or disable heads-up alerts for a saved item.

FR-29: The system shall compare each menu item's availability start and end times, in the context of the dining hall's weekly JSON schedule, with active heads-up subscriptions.

FR-30: The system shall generate a heads-up notification when a subscribed item reaches its scheduled availability window.

FR-31: The system shall record notification status so the same scheduled alert is not repeatedly sent for the same event unless configured otherwise. repeatedly sent for the same event unless configured otherwise.
### Staff/Admin and Analytics
FR-32: The system shall allow authorized PantherDining staff/admin users to manage dining hall, station, and menu records.

FR-33: The system shall allow authorized staff/admin users to view student reviews.

FR-34: The system shall allow authorized staff/admin users to moderate reviews according to defined moderation rules.

FR-35: The system shall display aggregate ratings by dining hall, station, and menu item.

FR-36: The system shall provide semester-long review history and trend information.

FR-37: The system shall allow staff/admin users to identify changes in rating performance over time.

FR-38: The system shall restrict administrative functions to authorized staff/admin accounts.
### Data Integrity
FR-39: The system shall enforce required relationships between users, reviews, menu items, stations, dining halls, and tags.

FR-40: The system shall preserve review timestamps and associated menu-item information.

FR-41: The system shall maintain many-to-many relationships between menu items and dietary/allergen tags.

FR-42: The system shall maintain consistent aggregate rating calculations when reviews are added, edited, or removed.

## Non-Functional Requirements
### Usability
NFR-01:The system shall use a consistent navigation structure and visual style across pages.

NFR-02: A student shall be able to reach a menu item's ratings/reviews without navigating through unnecessary pages.

NFR-03: Search and filter controls shall use understandable labels.

NFR-04: The interface shall provide clear feedback after review submission, saving an item, changing an alert, or completing another account action.

NFR-05: The application shall support keyboard-accessible navigation for core interactions.
### Accessibility
NFR-06: The interface shall provide readable text, meaningful labels, and accessible form controls.

NFR-07: Important information shall not be conveyed by color alone.

NFR-08: Images/icons used for meaningful content shall have appropriate alternative text or accessible labels.
### Performance
NFR-09: Under normal project loads, common browsing, search, and review-display requests should return within 2 seconds after the server receives the request.

NFR-10: The system should support concurrent peak-meal-period users without noticeable degradation of core browsing and review functions.

NFR-11: Rating aggregates should be cached or efficiently queried so that frequent reads do not unnecessarily overload the database.
### Reliability & Availability
NFR-12: The system shall preserve committed reviews and saved-item changes after successful submission.

NFR-13: Database failures shall not result in partially committed review records.

NFR-14: The application shall log application errors sufficient for developers to diagnose failures.

NFR-15: The notification workflow shall tolerate temporary notification-service failures by retaining an appropriate retry/error status.
### Security
NFR-16: Data transmitted between the browser and server shall use HTTPS.

NFR-17: Passwords shall never be stored as plaintext.

NFR-18: The backend shall enforce authorization on administrative endpoints rather than relying only on frontend controls.

NFR-19: User input shall be validated and safely handled to reduce injection and other common web vulnerabilities.

NFR-20: Sessions/tokens shall expire according to the authentication strategy.

NFR-21: Administrative actions shall be auditable through appropriate logs.
### Scalability and Maintainability
NFR-22: The application shall use a modular separation between frontend, backend, and database responsibilities.

NFR-23: The database schema shall be normalized enough to avoid unnecessary duplication of core dining data.

NFR-24: Source code shall be maintained in a version-control system.

NFR-25: Configuration values such as database credentials and notification-service keys shall not be hard-coded into source files.

NFR-26: The application shall support current versions of major modern browsers such as Chrome, Edge, Firefox, and Safari.

NFR-27: The interface shall be usable on desktop and mobile-sized screens.

## Interfaces
| **Type** | **Desc.** |
|----------|-----------|
| User Interface | The web GUI shall provide pages/components for authentication, dining hall selection, station/menu browsing, search and filtering, item details, reviews, and staff analytics. |
| Software Interfaces | * The frontend shall communicate with the backend through documented HTTP/HTTPS API endpoints. <br> *   The backend shall communicate with the relational database through a database access layer using PostgreSQL. <br> * The backend may communicate with an external notification service to deliver heads-up alerts. <br> * A future menu-data integration may import or synchronize menu information from an approved GSU/PantherDining source.|
| Communication Interfaces | Browser-to-server communication shall use HTTPS. API requests and responses should use JSON unless a specific integration requires another format. |
| Hardware Interfaces | No specialized hardware is required for the core web application. Users need an internet-connected device with a supported web browser. |

## Data Requirements
PostgreSQL stores each dining hall's weekly schedule in a JSON column; the application defines and interprets the JSON structure. Each menu item has separate availability start and end time columns. The backend connection is configured through environment variables supplied by Doppler for shared development-- credentials must not be stored in source control

The core relational entities identified for the project are:
| **Entity** | **Purpose** |
|------------|-------------|
| Dining Halls | Patton, Piedmont Central, and Piedmont North. |
| Stations | Stations belonging to a dining hall. |
| Menu Items | Food items offered by a station for a meal period/date. |
| Reviews | Student rating/review records associated with a user and menu item. |
| Dietary/Allergen Tags | Structured tags applied to menu items and/or supported review classifications. |
| Menu Availability | Scheduled availability used by browsing and heads-up alerts. |

**Key relationships**: a Dining Hall has many Stations; a Station has many Menu Items; a User has many Reviews; a Menu Item has many Reviews; Menu Items and Dietary/Allergen Tags have a many-to-many relationship;

## Architecture and Tech Decisions
see [ARCHITECTURE.md](ARCHITECTURE.md) for the diagrams and file layout
everything is built from; as well as more in depth architectural information

The recommended architecture is a three-tier web architecture: presentation layer, application/API layer, and relational data layer. This matches the team's separation of frontend, backend, database, and testing responsibilities.
| **Layer/Technology** | **Choice** | **Reason** |
|----------------------|------------|------------|
| Frontend | React + JavaScript/TypeScript + HTML/CSS + Vite | Build the responsive GUI, navigation, search/filter controls, review forms|
| Backend | Java + Spring Boot + Spring MVC | review rules, filtering, aggregation. |
| Database | PostgresSQL | Store normalized relational data for users, halls, stations, items, reviews, tags, saved items, availability, and notification events. |
| Data Access | Spring Data JPA / Hibernate | Map Java domain objects to relational tables and reduce repetitive database-access code |
| Frontend Testing | Vitest, Testing Library, Playwright | Test frontend components and browser workflows. |
| Backend Testing | JUnit + Spring Boot Test with H2 | Test business rules, API endpoints, integration behavior, and critical UI workflows. Run backend tests against an in-memory H2 database configured in PostgreSQL compatibility mode, without touching shared PostgreSQL instance. |
| Version Control | Git/GitHub | Coordinate team development, code review, and configuration management. |
| Secrets | Doppler | Supply shared development database credentials to authorized team members without committing credentials. |
| Deployment/Cloud | Cloud-hosted application and managed PostgresSQL instance | Provide a shared environment for the team and final demonstration, exact provider can be selected based on course constraints. |
### Flow
Student/Staff browser -> React/Vite frontend -> Spring Boot REST API -> PostgreSQL database

Spring Boot applies authorization and business rules before reading or modifying database records.

Staff analytics are generated from stored review history and aggregate queries rather than from manually collected feedback.

## Security and Privacy
Authentication shall be required for actions such as submitting reviews.

HTTPS shall protect credentials, reviews, profile data, and other application traffic in transit.

Only information necessary for the application's functions should be stored.

Administrative and moderation actions should be logged without exposing credentials or sensitive secrets.

## Testing and Acceptance
Integration and testing are assigned to Jalen with Bryan as backup. Tests should trace back to the functional and non-functional requirements in this document.
| **Area** | **Acceptance Examples** |
|----------|-------------------------|
| Search/Filtering | Search by item and filter by hall, station, meal period, rating, and dietary/allergen tag. |
| Reviews | Create, edit, delete, duplicate prevention, aggregate recalculation, moderation |
| Database | Foreign-key integrity, required fields, transaction behavior, aggregation correctness. |
| Responsive UI | Desktop and mobile-sized layouts, keyboard-accessible core workflows. |

## Supportability and Maintenance
Source code is stored in a shared Git repository.
https://github.com/BryanJG10/CSC4350-Group-2

The team shall use pull requests/code review for significant changes where practical.

The team shall keep database schema changes documented and reproducible.

Environment-specific secrets shall be stored outside committed source code.

Meeting summaries and project decisions shall be recorded in the team's designated summary channel.

The SRS shall be updated when approved scope or requirements change.

## Risks and Possibe Future Enhancements
| **Risk** | **Impact** | **Mitigation** |
|----------|------------|----------------|
| Menu-data availability | The heads-up feature depends on accurate scheduled menu data. | Use a controlled menu-data source for the MVP and design the backend so a future approved import can be added. |
| Review abuse | Spam, duplicate accounts, and review bombing can reduce trust. | Require authentication, enforce review-integrity rules, rate-limit submissions, and provide moderation. |
| Peak traffic | Dining decisions happen around concentrated meal periods. | Cache aggregates and optimize indexed queries. |
| Verified visits | Actual meal-swipe verification may require an unavailable external system. | Treat transaction-linked verified reviews as a future enhancement unless an approved integration is available. |

**Future Enhancements Include**:
*   Verified-visit reviews tied to an approved meal-plan or meal-swipe transaction
*   Personalized recommendations based on a student's past ratings and dietary preferences
*   Automated trend detection for sudden week-over-week station or item rating changes
*   Push notifications in addition to email/browser notifications
*   More advanced anti-spam and fraud detection
*   Additional GSU dining locations if the project scope expands
*   Add Heads-Up Notification system, authentication and authorization for separate user accounts, and database to store saved menu items