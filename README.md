# Java Learning Lab

A growing collection of Java exercises, challenges, small applications, and database experiments. Each topic lives in its own IntelliJ IDEA project and focuses on a specific Java concept or practical programming workflow.

This repository is best explored as a learning journey: start with object-oriented fundamentals, move through collections and functional programming, then continue into file processing, concurrency, JDBC, and JPA.

## Repository Snapshot

- **179 Java source files** across independent practice projects
- **4 SQL scripts** for a music database and stored routines
- IntelliJ IDEA project metadata (`.iml` files)
- Console-first examples with many standalone `main` methods
- No single root build system: projects are intentionally independent

## Learning Path

### 1. Object-Oriented Java

Build the foundation with classes, constructors, encapsulation, inheritance, polymorphism, interfaces, composition, and abstraction.

- `BankAccount`
- `BankSystem_Autoboxing`
- `CompositionChallenge`
- `ComputerFactory`
- `Inheritance`
- `InheritanceChallenge`
- `Interface_Challenge`
- `Interfaces`
- `Polymorphism`
- `PolymorphismChallenge`
- `StoreFront_Abstraction_Practice`
- `TheObjectClass`

### 2. Generics and Collections

Practice reusable types, bounded generics, lists, sets, maps, sorting, comparators, and collection-based application logic.

- `Collections` - collection methods, contacts, sets, maps, games, and an adventure map
- `Generic_Class` - generic teams and sports teams
- `GenericClass_Challenge` - generic layers and mappable objects
- `GenericExtra` - query lists, students, and comparators
- `NestedClasses` - nested classes and employee sorting

### 3. Functional Programming

Explore lambdas, method references, chaining, streams, optional values, mapping, collecting, and terminal operations.

- `Lambda_Expression`
- `LambdaChallenge`
- `MethodReference`
- `Streams` - stream operations, student engagement, optional values, and a bingo game

### 4. File and Data Processing

Work with paths, directories, readers and writers, exceptions, random-access files, data streams, CSV data, JSON, and file walking.

- `Inp__Out and File Operations`
- Root-level `files/` sample data
- CSV, JSON, fixed-width, text, and indexed student-data examples
- US population and student activity datasets

### 5. Multithreading and Concurrency

Study threads, synchronization, executors, parallel streams, inter-thread communication, producer-consumer patterns, scheduling, file watchers, and thread coordination.

- `Multithreading and Concurrency`

### 6. Practical Console Applications

Use object-oriented design to model familiar domains and build complete console workflows.

- `Fast-food-restaurant-app` - meals, burgers, drinks, sides, toppings, and itemized orders
- `GroceriesChallenge`
- `ReportPorject` - student report modeling
- `Collections` - theatre booking, card games, and an adventure game

### 7. Database Programming

Connect Java applications to relational databases and map music-domain entities with persistence APIs.

- `JDBC` - MySQL connections, queries, prepared statements, callable statements, transactions, and order management
- `JPA` - entities and queries for artists, albums, and songs
- `ALL_SQL_Files` - MySQL schema, seed data, album/song procedures, and order scripts

## Folder Guide

| Folder | Focus |
| --- | --- |
| `ALL_SQL_Files` | MySQL music database scripts and stored routines |
| `BankAccount` | Encapsulation and account operations |
| `BankSystem_Autoboxing` | Autoboxing and a banking exercise |
| `Collections` | Lists, sets, maps, sorting, games, and bookings |
| `CompositionChallenge` | Composition with a smart kitchen model |
| `ComputerFactory` | Product creation and computer composition |
| `Fast-food-restaurant-app` | Extensible meal-ordering console application |
| `Generic_Class` | Generic classes and sports teams |
| `GenericClass_Challenge` | Generic layers and mapped objects |
| `GenericExtra` | Generic query utilities and comparators |
| `GroceriesChallenge` | Grocery-list challenge |
| `Inheritance` | Basic animal inheritance hierarchy |
| `InheritanceChallenge` | Employees, salaried workers, and hourly workers |
| `Inp__Out and File Operations` | Java NIO, file I/O, CSV, JSON, and indexed data |
| `Interface_Challenge` | Mappable buildings and utility lines |
| `Interfaces` | Animals, birds, jets, trucks, and interfaces |
| `JDBC` | Java Database Connectivity with MySQL |
| `JPA` | Jakarta Persistence entities and music queries |
| `Lambda_Expression` | Lambda expressions and functional interfaces |
| `LambdaChallenge` | Lambda practice challenges |
| `M Ys` | Workspace placeholder folder |
| `MethodReference` | Method references and chained lambdas |
| `Multithreading and Concurrency` | Threads, executors, synchronization, and parallel work |
| `NestedClasses` | Nested classes and employee comparators |
| `Polymorphism` | Movie and runtime polymorphism examples |
| `PolymorphismChallenge` | Car hierarchy and polymorphic behavior |
| `ReportPorject` | Student reports and inheritance |
| `StoreFront_Abstraction_Practice` | Abstract products, furniture, art, and storefronts |
| `Streams` | Stream pipelines and student-engagement analysis |
| `TheObjectClass` | Core `Object` methods |

## Getting Started

### Requirements

- Java Development Kit (JDK) 17 or newer
- IntelliJ IDEA or another Java IDE
- MySQL 8.x only for the JDBC and JPA examples
- Maven or Gradle is not required for the standalone exercises

### Open the Projects

1. Open the repository folder in IntelliJ IDEA.
2. Open the individual project folder you want to study.
3. Mark its `src` directory as a Sources Root if IntelliJ does not detect it automatically.
4. Run the desired class containing `public static void main(String[] args)`.

The `.iml` files identify the original IntelliJ project boundaries. Most folders are deliberately small and can be run independently.

### Run a Simple Example from PowerShell

From an individual project folder:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out (Get-ChildItem -Recurse -Filter *.java).FullName
java -cp out Main
```

For classes with a package declaration, run the fully qualified class name. For example:

```powershell
java -cp out Adarsh.com.Main
```

The exact entry point varies by project, so inspect the available `Main.java` files before running a package-based example.

## Database Examples

The database projects use MySQL rather than an embedded database.

### Music Database

1. Start a local MySQL 8 server.
2. Execute `ALL_SQL_Files/music_database.sql` in MySQL Workbench or the MySQL client.
3. Review the connection settings used by the selected JDBC or JPA example.
4. Run the corresponding Java entry point from IntelliJ.

The music schema models:

```text
artists -> albums -> songs
```

It also includes an `albumview` view that combines album, artist, and track information.

### JDBC Storefront Example

The JDBC challenge can create a `storefront` schema containing orders and order details. Configure MySQL credentials through environment variables before running examples that read them:

```powershell
$env:MYSQLUSER = "your_mysql_user"
$env:MYSQLPASS = "your_mysql_password"
```

Never commit real passwords, connection tokens, or local database credentials.

## Suggested Exploration Order

1. `BankAccount` and `TheObjectClass`
2. `Inheritance`, `Polymorphism`, and `Interfaces`
3. `CompositionChallenge` and `ComputerFactory`
4. `Collections` and the generic projects
5. `Lambda_Expression`, `LambdaChallenge`, and `MethodReference`
6. `Streams`
7. `Inp__Out and File Operations`
8. `Fast-food-restaurant-app` and `StoreFront_Abstraction_Practice`
9. `Multithreading and Concurrency`
10. `JDBC`, `JPA`, and `ALL_SQL_Files`

## Repository Notes

- This is a collection of educational projects, not a single production application.
- Some folder and class names preserve their original exercise naming, including spelling variations such as `ReportPorject`.
- Some examples are intentionally incomplete challenges or demonstration snippets.
- File-based examples may use paths relative to the project directory.
- Database examples require local services and external dependencies that are not needed by the core Java exercises.

## Learning Goals

By working through the repository, you can practice:

- Java syntax and control flow
- Encapsulation, inheritance, composition, interfaces, and polymorphism
- Generics, collections, comparators, and nested classes
- Lambda expressions, method references, streams, and `Optional`
- Exception handling and Java NIO file APIs
- JSON, CSV, fixed-width, and indexed data processing
- Threads, executors, synchronization, and producer-consumer design
- JDBC transactions, generated keys, prepared statements, and SQL
- JPA entity mapping and relational data modeling

## About the Author

This repository is created and maintained by **Adarsh Singh**.

Adarsh is building practical Java experience through focused exercises, coding challenges, and small applications. His work in this repository covers object-oriented programming, collections, generics, functional programming, file processing, multithreading, JDBC, JPA, and SQL database design.

The projects are intentionally kept as separate examples so that learners can study one concept at a time, run the code, experiment with it, and build on the ideas in later projects.

## License

This repository is available under the [MIT License](LICENSE). You are welcome to use, copy, modify, and share the learning examples, provided the license notice is retained.
