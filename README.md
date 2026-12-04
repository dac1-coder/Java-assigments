# Java Coursework

Java programming assignments from my Computer Science degree at the University of Kent. Each assignment is a command-line program that reads from standard input and prints a result, written without relying on built-in maths or data structure shortcuts where the brief didn't allow them.

## Assignments

| # | Project | Summary | Key ideas |
|---|---------|---------|-----------|
| 1 | [Integer Root Finder](Assignment1) | Finds the whole-number solution to x⁴ + x = y for very large inputs | Binary search, monotonic functions, avoiding overflow |
| 2 | [Second Nearest City](Assignment2) | Given a list of co-ordinates, outputs which city is the second closest to the central hub | Distance calculations, tracking the best two in one pass, tie-breaking |
| 3 | [Concatenation Subsets](Assignment3) | Counts the subsets of a set of strings where one string can be built by joining the others | Recursive backtracking, `HashSet`, duplicate removal |

Each folder has its own README with the problem description, an example, how the solution works, and how to run it.

## Technologies

- Java (JDK 8 or later)
- Input via `java.util.Scanner`, run from the command line

## Running any assignment

From inside an assignment's folder:

```
javac Main.java
java Main
```

Then type the input and press Enter, or pipe it in, for example:

```
echo "630" | java Main
```

See each assignment's README for example inputs and expected outputs.

## About

I'm a Computer Science student at the University of Kent. These projects helped me practise algorithms, recursion and problem solving in Java.
