# RideWise — Modular Ride Sharing System

RideWise is a console-based ride-sharing application inspired by platforms like Uber and Ola.

The project is designed to demonstrate strong Low-Level Design (LLD) concepts using:
- OOP Principles
- SOLID Principles
- Strategy Pattern
- Composition over Inheritance
- Clean Architecture
- Low Coupling and High Cohesion

---

# Features

- Register Riders
- Register Drivers
- View Available Drivers
- Request Ride
- Match Drivers Dynamically
- Dynamic Fare Calculation
- Complete Ride
- Track Ride Lifecycle
- Exception Handling
- Unit Testing using JUnit

---

# Tech Stack

- Java
- Maven
- JUnit 5
- OOP
- Collections Framework

---

# Project Structure

```text
src/
├── main/
│   └── java/
│       └── com/
│           └── airtribe/
│               └── ridewise/
│
│                   ├── model/
│                   ├── strategy/
│                   ├── service/
│                   ├── exception/
│                   ├── util/
│                   └── Main.java
│
├── test/
│   └── java/
│       └── com/
│           └── airtribe/
│               └── ridewise/
│
│                   ├── FareStrategyTest.java
│                   ├── RideMatchingStrategyTest.java
│                   └── RideServiceTest.java
│
docs/
├── SOLID_Reflection.md
└── Object_Relationships.md
```

---

# Core Design Principles

## SOLID Principles

### SRP — Single Responsibility Principle

- RiderService handles rider operations
- DriverService handles driver operations
- RideService handles ride orchestration

---

### OCP — Open Closed Principle

New pricing and driver matching strategies can be added without modifying existing business logic.

Example:
- SurgeFareStrategy
- RatingBasedDriverStrategy

---

### LSP — Liskov Substitution Principle

All strategy implementations are interchangeable.

Example:

```java
FareStrategy strategy =
        new PeakHourFareStrategy();
```

---

### ISP — Interface Segregation Principle

Small focused interfaces are used:
- FareStrategy
- RideMatchingStrategy

---

### DIP — Dependency Inversion Principle

RideService depends on abstractions rather than concrete implementations.

```java
private final FareStrategy fareStrategy;
private final RideMatchingStrategy rideMatchingStrategy;
```

---

# Design Patterns Used

## Strategy Pattern

Used for:
- Driver Matching
- Fare Calculation

Strategies can be swapped dynamically during runtime.

---

## Dependency Injection

Strategies are injected through constructors.

```java
public RideService(
        DriverService driverService,
        RideMatchingStrategy rideMatchingStrategy,
        FareStrategy fareStrategy
)
```

---

# Why Composition Over Inheritance?

Composition was preferred over inheritance to:
- reduce coupling
- improve flexibility
- support runtime behavior changes
- keep the design scalable

Example:
- RideService HAS-A FareStrategy
- RideService HAS-A RideMatchingStrategy

---

# Object Relationships

| Relationship | Type |
|---|---|
| Rider → Ride | Association |
| Driver → Ride | Association |
| Ride → FareReceipt | Composition |
| RideService → Strategies | Composition |

---

# Ride Lifecycle

```text
REQUESTED
    ↓
ASSIGNED
    ↓
COMPLETED
```

OR

```text
REQUESTED
    ↓
CANCELLED
```

---

# Exception Handling

Custom exceptions used:
- NoDriverAvailableException
- RiderNotFoundException
- RideNotFoundException

The project uses defensive programming and input validation for robustness.

---

# Unit Testing

JUnit tests added for:
- Fare calculation
- Driver matching
- Ride completion
- Exception handling

---

# How To Run

## Run Application

```bash
javac com/airtribe/ridewise/Main.java
java com.airtribe.ridewise.Main
```

---

## Run Tests

```bash
mvn test
```

---

# Sample Console Features

- Add Rider
- Add Driver
- View Available Drivers
- Request Ride
- Complete Ride
- View All Rides

---

# Future Improvements

- Rating-based driver allocation
- Surge pricing
- Multiple vehicle support
- Ride cancellation charges
- GPS integration
- Database support
- REST APIs
- Authentication

---

# Design 

The project intentionally avoids unnecessary abstractions and over-engineering to follow:
- KISS
- DRY
- YAGNI

The focus is on maintainable and extensible architecture.

---

# Author

Anchal Garg