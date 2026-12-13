# Industrial Manager

A Java console application for managing industrial equipment, maintenance technicians, and maintenance interventions.

## Project Overview

Industrial Manager is an object-oriented programming project that models an industrial equipment fleet. It includes different equipment types (machines, robots, and sensors), technical data sheets, maintenance technicians, and a system for tracking maintenance interventions.

The project demonstrates how object-oriented programming concepts can be applied to a practical industrial management scenario.

## Features

- Add, display, search, update, and delete equipment.
- Filter equipment by operating status and sort it by maintenance cost.
- Manage technicians and check their availability.
- Create and close maintenance interventions while checking technician availability and required specialization.
- View maintenance intervention history.
- Detect sensor anomalies.
- Display an industrial equipment dashboard.
- Import and export equipment data in CSV format.
- Generate an industrial report in text format.
- Handle business-rule errors using custom exceptions.

## Technologies and Concepts

- **Language:** Java (JDK 17 or later)
- **Paradigm:** Object-Oriented Programming (OOP)
- **Data exchange:** CSV import and export
- **Documentation:** UML class diagram with Mermaid

## Repository Structure

```text
IndustrialManager/
├── src/                       # Java source code
├── tests/                     # Manual test scenarios
├── screenshots/               # Screenshots of application features
├── docs/
│   └── Rapport-projet.pdf      # Project report
├── UML_Class_Diagram.md        # Mermaid class diagram
├── .gitignore
└── README.md
```

## Requirements

- Java Development Kit (JDK) 17 or later.
- Verify that Java and the Java compiler are available:

```bash
java --version
javac --version
```

## Compile and Run

Run the following commands from the project root directory.

**Windows PowerShell**

```powershell
New-Item -ItemType Directory -Force build
javac -encoding UTF-8 -d build src\*.java
java -cp build Main
```

**Linux / macOS**

```bash
mkdir -p build
javac -encoding UTF-8 -d build src/*.java
java -cp build Main
```

The `build/` directory is created during compilation. It contains generated files and does not need to be committed to Git.

## Demo Data

At startup, the application automatically initializes six equipment items (two machines, two robots, and two sensors) and three technicians. CSV exports and the text report are generated on demand through the application menu. These generated files are excluded from version control by `.gitignore`.

## Tests and Screenshots

Manual validation scenarios are documented in [`tests/SCENARIOS_DE_TEST.md`](tests/SCENARIOS_DE_TEST.md). Screenshots illustrating the application and its features are available in the [`screenshots/`](screenshots/) directory.

## UML Class Diagram

The class diagram is available in [`UML_Class_Diagram.md`](UML_Class_Diagram.md). GitHub can render the Mermaid diagram directly in the Markdown file.

## Author

**Hafsa Tamazmouti**
