# Pokémon Arena: Abstract Architecture ⚡

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/Architecture-OOP-blue?style=for-the-badge)

## 📌 About the Project
This project is a Java-based Pokémon battle simulation designed to demonstrate advanced Object-Oriented Programming (OOP) principles. It focuses heavily on the structural differences and synergies between **Abstract Classes** and **Interfaces** to build a robust and type-safe domain model.

## 🚀 Technologies & Stack
* **Core Language:** Java (JDK 17+)
* **Development Paradigm:** Object-Oriented Programming (OOP)

## 🧠 Core Concepts Applied
This system showcases proficiency in the following backend architecture features:
* **Abstract Classes:** Creating an `AbstractPokemon` base template that encapsulates common state (attributes) and behavior, while preventing direct instantiation of generic objects.
* **Abstract Methods:** Forcing concrete subclasses to implement specific behaviors (e.g., `battleCry()`).
* **Interfaces:** Defining a strict `BattleReady` contract to guarantee battle mechanics across the hierarchy.
* **Polymorphism & Downcasting:** Iterating through a generic array of abstract objects and using the `instanceof` operator to trigger specialized methods safely.
* **Advanced Enums:** Managing domain constants (`ElementalType`) with encapsulated properties.
* **Access Modifiers:** Strategic use of `protected` for inheritance safety and `final` to prevent unauthorized subclassing of specific entities.

## ⚙️ How to Run
1. Clone the repository to your local machine.
2. Open the project in your preferred IDE (IntelliJ IDEA, Eclipse, VS Code).
3. Navigate to the `test` package and run the `ArenaTest` class to observe the polymorphic battle execution in the console.

---

## ⚖️ Legal Disclaimer
**This project is strictly for educational and study purposes.** It is not affiliated with, endorsed by, or sponsored by Nintendo, Game Freak, or The Pokémon Company. "Pokémon" and all associated names, concepts, and references are trademarks and copyrights of their respective owners. No commercial use is intended or allowed.

---
*Developed by Felipe as part of a Fullstack Developer study track, bridging solid backend architecture with a user-centric mindset.*
