# Student Course Registration System
Console Java application using JDBC and MySQL. Demonstrates OOP, prepared statements, CRUD operations and relational joins.

## Setup
1. Run `database/schema.sql` in MySQL.
2. Download MySQL Connector/J and put the JAR in `lib/`.
3. Set `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` environment variables if required.
4. Compile and run (Windows):
```powershell
javac -cp "lib/*" -d out src/main/java/com/rimsha/registration/*.java
java -cp "out;lib/*" com.rimsha.registration.Main
```
On macOS/Linux, replace `;` in the runtime classpath with `:`.

Menu: add student, view students, add course, register student, view registrations, exit.
Do not commit passwords or local JARs.
