1. Naming Conventions
- Finding 1 (Abbreviated parameter names): In add(String n, int a, double g), the parameters n, a, and g are single-letter abbreviations. They should be renamed to name, age, and grade for readability.
- Finding 2 (Vague method names): The methods add(...) and display() are overly generic. Renaming them to registerStudent(...) and displayAllStudents() better communicates their purpose.

2. Code Formatting
- Finding 3 (Missing whitespace and documentation): There are no blank lines separating the students list and the methods, and JavaDoc comments are missing, making the class harder to scan.

3. Logical Errors
- Finding 4 (Age and grade are discarded): The add method prints a (age) and g (grade) to the console, but only stores n (name) in ArrayList<String> students. Calling display() later cannot show any student's age or grade.
- Finding 5 (Duplicate registrations allowed): Calling add("John", 20, 85) twice in main() adds "John" twice without checking if the student is already registered.

4. Input Validation
- Finding 6 (Empty or blank names accepted): add("", -5, 150) accepts an empty string "" (or whitespace "   ") as a valid student name.
- Finding 7 (Invalid age accepted): add("", -5, 150) accepts a negative age (-5). Age should be validated within a realistic range (e.g., 1 to 120).
- Finding 8 (Out-of-range grade accepted): add("", -5, 150) accepts a grade of 150, exceeding the standard 0 to 100 grading scale.

5. Exception Handling
- Finding 9 (No exception or null handling): Passing null as the name (e.g., add(null, 20, 85)) or introducing interactive Scanner input without try-catch blocks can cause NullPointerException or InputMismatchException crashes.

6. Duplicate Code
- Finding 10 (Repeated System.out.println statements): In add(), four separate System.out.println statements are used to print student details, and formatting logic would have to be duplicated inside display() once full student records are stored. A Student model with a toString() method would eliminate this repetition.

7. Security
- Finding 11 (Unprotected mutable list & unsanitized input): static ArrayList<String> students has package-private access instead of private, allowing external classes in the same package to clear or tamper with student records directly. User strings are also stored without trimming or sanitizing control characters.

8. Maintainability
- Finding 12 (Lack of object-oriented model & hardcoded test calls): Storing raw strings instead of a dedicated Student class (name, age, grade) makes it difficult to add features like searching, updating grades, or calculating averages. Furthermore, main() hardcodes sample calls instead of providing a reusable interface or unit tests.