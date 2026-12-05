# Hostel Room Allocation System

A console-based Java application that manages hostel rooms and student allotments. Built as a Java micro project using core OOP concepts.

## Features

- Add rooms with a fixed number of beds
- Register students by USN
- Allot a room manually, or auto-allot the first vacant bed
- Prevents double allotment and overbooking
- Vacate, search and view reports (all rooms, vacant rooms, all students)
- Saves data to a text file and reloads it on start

## Tech Used

- Java 21
- VS Code
- Git
- GitHub

## Project Structure

- `Main.java` – Menu and user input
- `Hostel.java` – Rules and allocation logic
- `Room.java` – A room and its residents
- `Student.java` – Student details
- `FileStore.java` – Saving and loading data
- `HostelException.java` – Custom exception

