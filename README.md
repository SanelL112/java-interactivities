# Java interactivities

Practice the four CodeCheck exercises in IntelliJ IDEA. The classes in `src/main/java` are deliberately unfinished; the JUnit tests in `src/test/java` describe the expected behavior.

## Get started

1. Open this folder in IntelliJ IDEA using **File → Open**, and trust the project if prompted. Open it as a Maven project when offered.
2. Select a JDK of version 17 or newer in **File → Project Structure → Project**. Allow Maven to download its dependencies.
3. Open an exercise in `src/main/java`, replace the TODOs with your implementation, and run the matching test using the green arrow next to its test class or a test method. Alternatively, run `mvn test` in a terminal with Maven and a JDK installed.
4. Tests initially fail with `UnsupportedOperationException`: that is expected until you implement the methods. A green test means its checks pass.

## Exercises

- **Team**: names, match points, and returning the actual leading team.
- **Stapler**: constructors, open/closed state, staple count, and capacity.
- **Player**: scores, equality, and a shared high score.
- **LibraryBook**: book details, equality, and shared book statistics.

The source comments give the requirements. The tests are practice checks, not a guarantee of passing every possible CodeCheck test.
