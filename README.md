# Java Theme Park Manager

![Language](https://img.shields.io/badge/Language-Java-orange) ![Storage](https://img.shields.io/badge/Storage-CSV-lightgrey) ![Pattern](https://img.shields.io/badge/Pattern-OOP-blue) ![License](https://img.shields.io/badge/License-MIT-yellow) ![Status](https://img.shields.io/badge/Status-Active-brightgreen)

## Overview

Java console application for managing a theme park system. Handles visitors, rides, tickets, staff, and scheduling. Data is persisted via CSV files, and the system is designed with an object-oriented class hierarchy. Simulates real-world theme park operations including capacity management and ride queues.

## Features

- Visitor registration and ticket management
- Ride capacity and queue management
- Staff assignment per ride/zone
- Daily schedule generation
- CSV import/export for all entities
- Revenue and attendance summary reports
- Input validation and error handling

## Tech Stack

| Component | Technology |
|-----------|------------|
| Language | Java 17 |
| Data Persistence | CSV files (Java I/O) |
| Design | OOP, layered architecture |
| Build Tool | Maven (or IntelliJ direct) |
| IDE | IntelliJ IDEA |

## Project Structure

```
java-theme-park-manager/
├── src/gestorparque/
│   ├── Main.java              # Entry point
│   ├── Parque.java            # Park manager class
│   ├── Visitante.java         # Visitor entity
│   ├── Atraccion.java         # Ride entity
│   ├── Empleado.java          # Staff entity
│   └── GestorCSV.java         # CSV read/write utility
├── entrada_ejemplo.csv        # Sample data file
├── .gitignore
├── LICENSE
└── README.md
```

## How to Run

### Prerequisites
- Java 17+
- IntelliJ IDEA (or any Java IDE)

### Steps
1. Clone the repo:
   ```bash
   git clone https://github.com/NikoAndes/java-theme-park-manager.git
   ```
2. Open in IntelliJ IDEA.
3. Run `Main.java`.
4. Use the console menu to navigate the system.

### Sample Entry File Format (`entrada_ejemplo.csv`)
```
VISITANTE;ID;Nombre;Edad;Ticket
ATRACCION;ID;Nombre;CapacidadMax;Duracion
```

## What I Learned

- Building multi-entity management systems with OOP in Java
- CSV persistence strategies for complex object relationships
- Console application design with menu-driven UX
- Input validation and robust error handling
- Class hierarchy design for a real-world domain model

## Future Improvements

- [ ] Add a JavaFX GUI with park map visualization
- [ ] Replace CSV with SQLite database
- [ ] Implement ride queue simulation with wait time estimation
- [ ] Add seasonal pricing and discount logic
- [ ] Generate PDF/HTML reports for attendance

## Author

**Nicolas Isaza Sierra** — [GitHub @NikoAndes](https://github.com/NikoAndes)

Mechatronics engineering student | Java developer | UMNG, Colombia

## License

MIT License — see [LICENSE](LICENSE) for details.
