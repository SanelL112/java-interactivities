# Unit 3 review

The scanned review has been adapted for this project:

- `src/main/java/Unit3Review.java` contains questions 1-15 and 18-19, with space to write answers. It also points to questions 16 and 17.
- `src/main/java/Hiker.java` contains the worksheet's provided class. Fix the practice methods for questions 13-15 and implement `equals(Hiker)` for question 16. The question 14 method is named `setPartnerPractice` so the original `setPartner` still works for the tracing questions.
- `src/main/java/Rope.java` is the unfinished class for question 17.
- `src/test/java/HikerTest.java` and `RopeTest.java` check the programming exercises. Some tests intentionally fail until you fix or finish the methods. Questions 1-12 and 18-19 need written answers and are not graded by these tests.

In IntelliJ, let Maven load the project and open the matching test file. Use the green arrow beside a test class or individual test. Or run `mvn -Dtest=HikerTest,RopeTest test`. The existing project uses JDK 17+ and JUnit 5.

For questions 9 and 12, run each example separately: the static Hiker count starts at zero in a fresh program. The tests use count differences so that their order does not matter.
