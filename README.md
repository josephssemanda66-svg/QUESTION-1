# QN1 — Accounts UML (Ramadhan)

**Section A, Question 1** — Banking account hierarchy with UML-aligned design.

## Student

Ramadhan

## Package layout

Unlike a flat package, classes are split by responsibility:

| Package | Classes |
|---------|---------|
| `ramadhan.banking.contracts` | `Statement` interface |
| `ramadhan.banking.accounts` | `Account`, `SavingsAccount`, `CurrentAccount` |
| `ramadhan.banking.model` | `Customer` |
| `ramadhan.banking` | `Main` demo |

## Files

| File | Purpose |
|------|---------|
| `contracts/Statement.java` | Statement generation contract |
| `accounts/Account.java` | Abstract base account |
| `accounts/SavingsAccount.java` | Savings with interest |
| `accounts/CurrentAccount.java` | Current account with overdraft |
| `model/Customer.java` | Customer aggregating accounts |
| `Main.java` | Demonstration with boxed summary output |
| `diagrams/class-diagram.puml` | PlantUML class diagram |

## Compile and run

```bash
cd QN1-Accounts-UML
javac -d out src/ramadhan/banking/contracts/*.java \
              src/ramadhan/banking/accounts/*.java \
              src/ramadhan/banking/model/*.java \
              src/ramadhan/banking/Main.java
java -cp out ramadhan.banking.Main
```

## PlantUML

Open `diagrams/class-diagram.puml` in a PlantUML viewer or IDE extension.
