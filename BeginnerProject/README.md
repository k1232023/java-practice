# Beginner Java Project: Student Grade Calculator

This is a beginner-friendly console project. It asks for a student's mark and converts it into a letter grade.

## Grade rules

| Mark | Grade |
| --- | --- |
| 90 to 100 | A |
| 80 to 89 | B |
| 70 to 79 | C |
| 60 to 69 | D |
| 0 to 59 | F |

Marks below 0 or above 100 are rejected.

## Project structure

```text
BeginnerProject/
├── src/
│   └── Main.java
└── README.md
```

## Step 1: Create the project folder

The `BeginnerProject` folder is the root folder for this project. The `src` folder contains Java source files.

## Step 2: Understand the code

- `import java.util.Scanner;` imports Java's keyboard-input class.
- `public class Main` creates a class named `Main`. The file name must also be `Main.java`.
- `public static void main(String[] args)` is the entry point where the program starts.
- `Scanner input = new Scanner(System.in);` creates an object that reads keyboard input.
- `int mark = input.nextInt();` reads an integer and stores it in `mark`.
- `calculateGrade(mark)` sends the mark to a separate method that decides the grade.
- `if`, `else if`, and `else` choose different code paths based on conditions.
- `return` sends a value back from a method.
- `input.close();` releases the scanner resource when it is no longer needed.

## Step 3: Compile the program

Open a terminal in `BeginnerProject`, then run:

```powershell
javac src\Main.java
```

This creates `src\Main.class`, which contains Java bytecode.

## Step 4: Run the program

```powershell
java -cp src Main
```

Enter a whole number when prompted. For example:

```text
=== Student Grade Calculator ===
Enter a mark from 0 to 100:
87
Mark: 87
Grade: B
```

## Step 5: Try these changes

1. Change the grade limits and rerun the program.
2. Add a `System.out.println` message for each grade.
3. Change `A` to `Excellent` and the other grade names.
4. Add a loop so the program calculates several marks.
