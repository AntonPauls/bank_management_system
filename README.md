# Bank Management System

A desktop banking application built with Java Swing as a learning project. The current version covers the first step of customer registration. Users can enter personal details and save them to MySQL.

## How registration works

- The form requires a name, date of birth, gender, and marital status.
- Clicking **NEXT** saves all 11 fields to the `signup` table using JDBC and a `PreparedStatement`.
- After a successful save, the form clears and displays a new application number. If the insert fails, the form keeps the entered values.

Planned features include opening accounts, making deposits and withdrawals, and changing a PIN.

## Run the registration form

1. Open the project in your IDE as a Maven project using JDK 8 or later.
2. In MySQL, create the `bankmanagementsystem` database and its `signup` table. See the [column names and data types](INTERVIEW_NOTES.md#как-связаны-java-и-таблица-signup) in the interview notes (in Russian).
3. Check the MySQL connection settings in [Conn.java](src/main/java/org/example/Conn.java).
4. Run the `main` method in [SingUpOne.java](src/main/java/org/example/SingUpOne.java).

## Run the tests

From the project root, run `mvn test`. The database tests use an in-memory H2 database, so you can run them without MySQL.

| Test in [AppTest.java](src/test/java/org/example/AppTest.java) | What it verifies |
|---|---|
| `testSignupSavesAllFields` | Exactly one row is saved, and all 11 values match the input. |
| `testNameWithApostropheIsPreserved` | A name containing Cyrillic characters and an apostrophe is saved unchanged. |
| `testDuplicateFormNumberIsRejected` | The database rejects a second application with the same number. |
| `testClearFieldsResetsAllInputs` | Resetting the form clears seven text fields, the date, and both radio button selections. |

[Detailed test walkthrough in Russian](INTERVIEW_NOTES.md#7-что-доказывают-тесты)
