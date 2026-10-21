# LLD Movie Ticket Booking

Coding Gym example for practicing **Low-Level Design (LLD)** with a movie ticket booking system.

**This branch (`plain-java`) has no Gradle.** It is a plain IntelliJ / `javac` project so the class design is the only thing to look at. The `main` branch keeps the Gradle + test setup.

## What We Practice

- Requirement clarification
- Identifying core entities
- Assigning responsibilities
- Class relationships
- Extensibility and trade-offs
- Applying OOP / SOLID principles (pricing uses Strategy)

## Layout

```
src/
├── Main.java                 # demo walkthrough (strategy swap)
├── MovieBookingSystem.java   # booking facade
├── location/                 # Cinema, Room, Layout, Seat
├── showing/                  # Movie, Screening
├── ticket/                   # Ticket, Order, ScreeningManager
└── rate/                     # PricingStrategy + Normal / Premium / VIP
```

## How to run

Needs **JDK 25+** (`void main()`, `IO.println`).

**IntelliJ:** open this folder, mark `src` as Sources Root if needed, run `Main`.

**Command line** (from the repo root):

```bash
javac -d out src/Main.java src/MovieBookingSystem.java src/location/*.java src/rate/*.java src/showing/*.java src/ticket/*.java
java -cp out Main
```

`Main` books the same seats through one `bookTicket()` path, then swaps `PricingStrategy` at runtime (including a `StudentRate` added only in `Main`).
