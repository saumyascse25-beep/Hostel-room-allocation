# Hostel Room Allocation System

A small Java Swing semester project for managing hostel rooms.

## Features

- View rooms and their status: AVAILABLE, BLOCKED, or BOOKED
- Book an available room for a student
- Block an available room and unblock a blocked room
- Release a booked room back to available

The application starts with rooms 101 through 110. Room details are kept in memory and reset when the program closes.

## OOP concepts used

- **Classes and objects:** `Room`, `HostelManager`, `HostelApp`, and `Main`
- **Encapsulation:** room fields are private and accessed through methods
- **Constructors:** initialize rooms and application objects
- **Methods:** room state changes and user-interface actions are separated
- **Enum:** `Room.Status` limits a room to the three supported states

## Run

Install a JDK, open a terminal in this folder, then run:

```text
javac *.java
java Main
```

