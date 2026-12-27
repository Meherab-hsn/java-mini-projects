# Load Shedding Tracker

A small Java console project to log load shedding in my area — when the power went, and when it came back. In Bangladesh this is an everyday problem, so keeping a simple record of it felt more useful than another generic tracker.

## Features

- Add an outage with date, power-gone time, and power-back time
- Show all recorded outages with how long each one lasted
- Daily total load shedding for a date
- Weekly total load shedding for 7 days from a start date
- Worst day summary — the date with the most load shedding in total

## Concepts used

- Classes and objects
- Encapsulation
- `ArrayList`
- Loops and conditionals
- Menu-driven input
- `java.time.LocalDate`, `LocalTime`, and `Duration` for date and time calculation

## How to run

```bash
javac Main.java Outage.java
java Main
```
