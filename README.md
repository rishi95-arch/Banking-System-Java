# Banking System (Java OOP)

A simple console-based banking system using Java OOP concepts.

## Features

- Create a new bank account
- Deposit money into an account
- Withdraw money from an account
- Check account balance

## OOP Concepts Used

- **Encapsulation:** Account details are private and accessed using public methods.
- **Classes and Objects:** `Account`, `Bank`, and `Main` are separate classes with clear responsibilities.

## Project Structure

```text
src/
├── model/
│   └── Account.java
├── service/
│   └── Bank.java
└── main/
    └── Main.java
```

## How to Run

Run the `Main.java` file.

To compile and run from the terminal:

```bash
javac -d out src/model/Account.java src/service/Bank.java src/main/Main.java
```

Run the project:

```bash
java -cp out main.Main
```

## Notes

- This project uses only Java.
- No SQL or database is used.
- Account data is stored in memory while the program is running.

## Author

College Student Project
