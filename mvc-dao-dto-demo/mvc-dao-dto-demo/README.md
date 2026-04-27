# MVC + DAO + DTO Demo Project

A beginner-friendly Java project to learn and practice MVC, DAO, and DTO patterns.

---

## 📁 Project Structure

```
src/main/java/com/learn/
│
├── Main.java                  ← Entry point — wires everything together
│
├── model/
│   └── User.java              ← MODEL: core data + business rules
│
├── dto/
│   └── UserDTO.java           ← DTO: simple data carrier (no password!)
│
├── dao/
│   ├── UserDAO.java           ← DAO interface (the contract)
│   └── UserDAOImpl.java       ← DAO implementation (simulated DB)
│
├── controller/
│   └── UserController.java    ← CONTROLLER: handles logic, converts Model→DTO
│
└── view/
    └── UserView.java          ← VIEW: displays data to the user
```

---

## ▶️ How to Run in VS Code

### Requirements
- Java 17+
- Maven
- VS Code with **Extension Pack for Java** installed

### Steps
1. Open the `mvc-dao-dto-demo` folder in VS Code
2. Open `Main.java`
3. Click **Run** above the `main` method
   — or run in terminal: `mvn compile exec:java -Dexec.mainClass="com.learn.Main"`

---

## 🔄 The Flow (always remember this!)

```
User Request
    ↓
Controller        ← receives the request
    ↓
DAO               ← talks to the database, returns Model
    ↓
Controller        ← converts Model → DTO
    ↓
View              ← displays the DTO data
```

---

## 💡 Key Concepts

| Concept | Role | Has Logic? | Talks to DB? |
|---------|------|-----------|--------------|
| **Model** | Core data structure | ✅ Yes | ❌ No |
| **DTO** | Data carrier between layers | ❌ No | ❌ No |
| **DAO** | Database operations | ✅ Yes | ✅ Yes |
| **Controller** | Orchestrates the flow | ✅ Yes | ❌ No |
| **View** | Displays data | ❌ No | ❌ No |

---

## ✏️ Things to Try (Exercises)

1. **Add `updateUser()`** — add it to the DAO interface, implement it, and call it from the Controller
2. **Add `findByName()`** — search users by name in the DAO
3. **Create a `Product`** — make a full Product model, DTO, DAO, and wire it to the controller
4. **Add validation** — in the Controller, check that name/email are not empty before saving
5. **Add a second DAO** — create `UserDAOFakeImpl` that always returns dummy data, swap it in Main without changing anything else

---

## 🧠 Why DTO and not just Model?

The `User` model has a `password` field.
The `UserDTO` does NOT — so we never accidentally send passwords to the View or over an API.
DTOs let you control exactly what data leaves each layer.
