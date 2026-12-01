# Munchkin-JavaFX

A non-commercial, fan-made digital adaptation of the tabletop card game **Munchkin**, developed in **Java** with a **JavaFX** graphical user interface. Built as a final group project for the Object-Oriented Programming course (*Programmazione ad Oggetti*) at the University of Bologna (Alma Mater Studiorum – Campus of Cesena).

---

## Overview & Key Features

The application enables local turn-based multiplayer matches on a single device, automating game rules, combat resolution, and card effects through an extensible object-oriented architecture.

* **Local Multiplayer & Turn Management:** Full turn lifecycle handling (door exploration, combat, looting/charity, and victory condition verification).
* **Data-Driven Card System (JSON):** Door and Treasure cards (monsters, races, classes, equipment, potions, and special effects) are defined externally in JSON files and dynamically loaded without hardcoding card-specific classes.
* **Modular Effect & Restriction Engine:** Composable effects, bonuses, and equipment slot/class/race restrictions designed for maximum code reuse.
* **Combat & Player Interactions:** Automated combat strength calculation, temporary modifiers, alliances/help requests, sabotage cards, "Bad Stuff" (*Brutte Cose*) penalties, and escape attempts.
* **Optional "Cheat & Accuse" Mode (*Barare e Accusare*):** When enabled, players can intentionally bypass selected game restrictions while opponents can raise accusations verified by the system through deferred rule validation.
* **JavaFX GUI & MVC Architecture:** Clean separation between domain model, game logic, and user interface.

---

## Architecture & Project Structure

The codebase follows the **Model-View-Controller (MVC)** pattern and is organized into four independent functional modules communicating through shared interfaces in the `api` package:

```text
src/
├── main/
│   ├── java/it/unibo/munchkin/
│   │   ├── api/          # Shared cross-module interfaces
│   │   ├── model/        # Domain entities, game state, rules, and effects
│   │   ├── view/         # JavaFX UI components, layouts, and screens
│   │   └── controller/   # Turn flow, combat engine, JSON loader, and validation
│   └── resources/
│       ├── cards/        # External JSON definitions for Door and Treasure decks
│       ├── fxml/         # JavaFX FXML layouts
│       └── css/          # Stylesheets
└── test/
    └── java/it/unibo/munchkin/   # JUnit 5 unit and integration tests
```

---

## Requirements & Getting Started

### Prerequisites
* **Java Development Kit (JDK) 21** or higher
* **Git**

*(No local Gradle installation is required; the project includes the Gradle Wrapper).*

### Running from Source
1. Clone the repository:
   ```bash
   git clone <URL_DELLA_VOSTRA_REPO>
   cd Munchkin-JavaFX
   ```
2. Launch the application using the Gradle Wrapper:
   * **macOS / Linux:**
     ```bash
     ./gradlew run
     ```
   * **Windows:**
     ```bat
     gradlew.bat run
     ```

### Running Tests & Quality Checks
To execute the JUnit 5 test suite and static code analysis (`Checkstyle`, `PMD`, `SpotBugs`, `Javadoc`):
```bash
./gradlew check
```

### Building the Executable Fat-JAR
To package the application and all cross-platform JavaFX dependencies into a single runnable JAR (`build/libs/`):
```bash
./gradlew shadowJar
java -jar build/libs/Munchkin-JavaFX-*-all.jar
```

---

## Authors & Module Responsibilities

* **Daniele Mastroianni** — Cards, Decks, JSON Loading & Modular Effect System
* **Alexandra Strimbei** — Game Loop, Turn Management, Rules & "Cheat & Accuse" Mode
* **Ruggero Facchini** — Players, Characters, Inventories & Equipment Restrictions
* **Valentina Scanzano** — Combat Engine & Player Interactions

---

## Resources & Libraries

* **JavaFX** — Cross-platform graphical user interface
* **Jackson Databind** — JSON parsing and card deserialization
* **JUnit 5 (Jupiter)** — Automated unit and integration testing
* **Gradle Java QA Plugin** — Static code analysis and style enforcement

---

## License & Disclaimer

This project is licensed under the **MIT License** — see the [LICENSE](LICENSE) file for details.

> **Disclaimer / Copyright Notice:**  
> This is an unofficial, non-commercial, fan-made university project created strictly for educational and portfolio purposes. All graphical assets and custom implementations in this repository are original or open-source. *Munchkin* is a registered trademark of Steve Jackson Games Incorporated; this software is neither affiliated with, endorsed by, nor sponsored by Steve Jackson Games.