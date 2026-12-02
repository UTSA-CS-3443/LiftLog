
# LiftLog

**B.A.A.D Engineers | UTSA CS 3443 – Application Programming**

## Description

LiftLog is a desktop fitness application designed to help users organize, manage, and track their weightlifting workouts. Users can create workouts, record exercises, track sets and repetitions, and manage their workout history.

The application is developed using Java, JavaFX, FXML, CSS, and Maven. Workout information is stored locally in a CSV file, allowing users to access previously saved workouts after closing and reopening the application.

## Contributors

- [Dominic Gasper](https://github.com/dgasp24)
- [Aulon Brokaj](https://github.com/brokajaulon)
- [Brooke Freeman](https://github.com/BroFreeman)
- [Anisha Khandaker](https://github.com/akhandaker06)

## Features

- **Home:** Displays the current date and up to three of the most recent workouts.
- **Add Workout:** Create workouts with multiple exercises, sets, repetitions, and weights.
- **Workout History:** View, edit, and delete previously saved workouts.
- **Weight Converter:** Convert weights between pounds and kilograms.
- **Interactive Navigation:** Highlights the currently selected navigation screen.
- **Local Storage:** Saves workout information between application sessions.
- **Input Validation:** Prevents users from entering invalid workout information.

## Application Screenshots

<h3 align="center">Home Screen</h3>

<p align="center">
    <img src="Screenshots/Home.png" width="650" alt="Home Screen">
</p>

<table align="center">
    <tr>
        <th>Add Workout</th>
        <th>Workout History</th>
    </tr>
    <tr>
        <td><img src="Screenshots/AddWorkout.png" width="400"></td>
        <td><img src="Screenshots/History.png" width="400"></td>
    </tr>
    <tr>
        <th>Edit Workout</th>
        <th>Weight Converter</th>
    </tr>
    <tr>
        <td><img src="Screenshots/EditWorkout.png" width="400"></td>
        <td><img src="Screenshots/Converter.png" width="400"></td>
    </tr>
</table>

## System Requirements

- Java Development Kit (JDK 25 recommended)
- JavaFX
- Apache Maven or the included Maven Wrapper
- IntelliJ IDEA (recommended)
- Windows, macOS, or Linux
- Internet access for initial setup and dependency downloads

Internet access is not required during normal application use.

## Installation and Running Instructions

### Step 1: Clone the Repository

```bash
git clone https://github.com/UTSA-CS-3443/LiftLog.git
cd LiftLog
```

### Step 2: Configure the Project

1. Open the LiftLog project in IntelliJ IDEA.
2. Open the project as a Maven project.
3. Configure the Project SDK to JDK 25.
4. Allow Maven to download the required dependencies.
5. Ensure the working directory is set to the root of the LiftLog project.

### Step 3: Run the Application

Run the appropriate command from the project's terminal.

**Windows:**

```powershell
.\mvnw.cmd clean javafx:run
```

**macOS/Linux:**

```bash
./mvnw clean javafx:run
```

If Maven is already installed, the application can also be launched using:

```bash
mvn clean javafx:run
```

The main application class is:

```text
edu.utsa.cs3443.liftlog.LiftLogApplication
```

## Required Files

All necessary application files are included in the repository, including Java source files, FXML layouts, CSS stylesheets, images, and workout data.

Workout information is stored in:

```text
data/workouts.csv
```

This file must remain in the data directory and be accessible and writable by the application.

No external databases, API keys, or additional data files are required.

## Project Structure

```text
LiftLog/
├── data/
│   └── workouts.csv
├── Screenshots/
├── src/
│   └── main/
│       ├── java/
│       │   └── edu/utsa/cs3443/liftlog/
│       │       ├── Controller/
│       │       ├── model/
│       │       └── LiftLogApplication.java
│       └── resources/
│           └── edu/utsa/cs3443/liftlog/
│               ├── XML Files/
│               └── images/
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## Known Issues and Limitations

- The application window has a fixed size of 1100 x 750 pixels and cannot be resized.
- Differences between JavaFX versions may produce compatibility warnings.

## GitHub Repository

All application source code and required resources are located in the team's GitHub repository.

[UTSA-CS-3443/LiftLog](https://github.com/UTSA-CS-3443/LiftLog)
