Hotel Room Service API

Backend REST API for managing hotel room reservations, availability, and payments.
Built with Spring Boot, JPA (Hibernate), and PostgreSQL, following clean architecture and domain-driven principles.

Features:
Rooms

List all rooms
Check availability for:
a single room
all rooms in a given date range

Reservations:
Create reservation
Update check-in / check-out dates
Cancel reservation (with validation rules)
Automatic reservation completion (scheduler)
Cleanup of old reservations (scheduler)

Payments (Mocked):
Create payment for reservation
Payment simulation (PAID / FAILED)
Automatic refund on reservation cancellation
One payment per reservation enforced

Error Handling:
Centralized GlobalExceptionHandler
Consistent error response format
Custom domain exceptions with errorCode
Full validation support via @Valid

API Documentation:
Swagger UI via springdoc-openapi
Interactive API testing

Architecture Overview
controller
   ↓
service (business logic)
   ↓
repository (JPA)
   ↓
database (PostgreSQL)


Key architectural decisions:
DTOs for request/response isolation
No entity exposure in API responses
Business rules enforced in service layer
Centralized exception handling
Transactional consistency (@Transactional where needed)

Reservation Rules:

checkIn must be before checkOut
Minimum stay: 1 night
Reservation cannot be updated or cancelled:
on or after check-in date
if already cancelled or completed
Room availability is validated on:
creation
update

Payment Rules
One payment per reservation
Payment statuses:
PENDING
PAID
FAILED
REFUNDED

Reservation status is not overloaded with payment state
Payment logic is fully decoupled from reservation lifecycle

Error Response Format
All errors follow a unified structure:
{
  "errorCode": "ROOM_NOT_AVAILABLE",
  "message": "Room is not available for the selected dates",
  "status": 409,
  "timestamp": "2025-12-16T12:30:45Z",
  "path": "/reservations"
}

Example error codes:
ROOM_NOT_AVAILABLE
RESERVATION_ALREADY_CANCELLED
TOO_LATE_TO_CANCEL
PAYMENT_ALREADY_EXISTS
VALIDATION_ERROR

Schedulers

Daily job to:
mark finished reservations as COMPLETED
Cleanup job to:
remove old CANCELLED / COMPLETED reservations

Running the Project
Requirements
Java 21
Maven
PostgreSQL

Run locally
mvn clean spring-boot:run

Swagger UI
After starting the application:
http://localhost:8080/swagger-ui.html

Testing
Manual API testing via Swagger / Postman
Validation tested via invalid payloads
Error handling verified end-to-end

Possible Next Steps
Authentication & authorization (JWT)
Room pricing rules (seasonal pricing)
Partial refunds
Payment provider integration (Stripe mock → real)
Frontend (Angular / React)

Author
Backend implemented as a learning & showcase project with focus on:
clean architecture
domain-driven design
real-world backend patterns
