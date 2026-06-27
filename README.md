# learn-spring

Small, educational Java examples demonstrating tight vs loose coupling as part of learning Spring-style design principles.

## Overview
This repository contains two minimal examples that contrast how components interact:
- Tight coupling: a service directly depends on a concrete notification implementation.
- Loose coupling: a service depends on an interface (`NotificationService`) and receives a concrete implementation via constructor injection.

These examples are intentionally small and focused on the design difference rather than on Spring framework mechanics.

## Project structure
src/
  AppMain.java                 - example runner (in default package)
  looseCoupling/               - interface + implementation + service demonstrating loose coupling
    - NotificationService.java
    - emailNotification.java
    - userService.java
  tightCoupling/               - concrete implementation demonstrating tight coupling
    - NotificationService1.java
    - UserService.java

## How to compile & run (simple)
From the repository root, compile all Java sources into an output directory and run the main class:

```bash
javac -d out src/*.java src/looseCoupling/*.java src/tightCoupling/*.java
java -cp out AppMain
```

You should see console output showing the tight-coupling notification and the loose-coupling notification (messages printed by implementations).

## Notes & suggestions
- This repo currently uses default and mixed-case package naming. To follow Java conventions, consider renaming packages to all-lowercase (e.g., `loosecoupling`, `tightcoupling`) and using PascalCase for class filenames (e.g., `EmailNotification.java`, `UserService.java`).
- Adding a build system (Maven or Gradle) would make compiling and running easier and prepare the project for real Spring integration.
- If you want, next steps could include converting the examples into Spring-managed beans, adding unit tests, and adding a simple Maven/Gradle build.

## License
No license specified — add a LICENSE file if you plan to publicize reuse terms.
