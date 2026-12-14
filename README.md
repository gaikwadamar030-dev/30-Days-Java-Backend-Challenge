# 30 Days Java Backend Developer Challenge

One Java 17 learning project with separate packages and one launcher.

| Day | Project | Concepts |
|---|---|---|
| 01 | Employee Management | OOP, inheritance, overriding |
| 02 | Payment System | Interface, polymorphism |
| 03 | Student Management | HashMap, ArrayList, CRUD, sorting |
| 04 | Banking Application | Custom exceptions, BigDecimal |
| 05 | Employee Data Analysis | Streams, filtering, sorting, grouping |
| 06 | Product Filtering | Lambda expressions, Predicate, sorting |
| 07 | Ticket Booking | Threads, synchronization, join |

## Eclipse
1. Extract ZIP.
2. File > Import > General > Existing Projects into Workspace.
3. Select the extracted project root. Finish.
4. Make sure JavaSE-17 is configured. Open `src/main/java/com/amar/challenge/Main.java` and Run As > Java Application.

## VS Code / terminal
Open the extracted project folder with Java extensions installed. Or compile with JDK 17+ (PowerShell):

```powershell
$files = Get-ChildItem src/main/java -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac --release 17 -d out $files
java -cp out com.amar.challenge.Main
```

## Continue Day 08
Add SQL scripts in `database/day08/`. Later add Hibernate / Spring Boot Maven modules in this repository.

Day 07 is a simulation using one shared booking object; the thread execution order and final available tickets can vary. It is not a distributed production booking system.

## Notes
The payment and banking examples are educational simulations, no real money or payment APIs. Student and bank data remain in memory during a run and are lost on exit. Day 01 and 02 use double for simple teaching examples, not production monetary calculations. No external dependencies. Source is compiled with `--release 17`; tests are in `tests/SmokeTest.java`.

## Test (PowerShell, after compilation)
```powershell
javac --release 17 -cp out -d out tests/SmokeTest.java
java -cp out SmokeTest
```

## GitHub
Use one repository. Commit each completed package. Do not upload bin/out directories or credentials. Add your own actual screenshots when you run the code.

## Upload to existing GitHub repository
Extract the ZIP and open the inner project folder. Drag the `src` folder itself (not just its contents) into the repository root via Add file > Upload files. Also upload the updated README.md and tests folder; retain the Eclipse configuration files. Do not upload the ZIP itself as a substitute for source files.
