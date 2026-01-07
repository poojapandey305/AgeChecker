# Age Checker – Java Console Application

#Problem Statement
Build a Java console application that asks the user for their age and displays a message based on the age entered:

- If age is under 13 → “You’re too young to sign up.”
- If age is between 13 and 17 → “You can sign up with a parent’s permission.”
- If age is 18 or older → “Welcome! You can sign up.”

##  Technologies Used
- Java
- Scanner (for user input)
- IntelliJ IDEA

### File Description
- **Main.java**
    - Contains the `main` method
    - Uses `Scanner` to read user input
    - Calls the `checkAge` method from `AgeChecker`

- **AgeChecker.java**
    - Contains the `checkAge(int age)` method
    - Implements age-based logic using conditionals

---

## How to Run the Program
1. Open the project in IntelliJ IDEA
2. Navigate to `Main.java`
3. Run the `main` method
4. Enter your age when prompted in the console

---

## Learning Goals
- Practice Java conditionals (`if / else if / else`)
- Use `Scanner` for console input
- Understand separation of concerns
- Call methods across multiple Java classes

