# Concatenation Subsets

A Java command-line program that counts how many subsets of a set of strings contain one string that can be built by joining all the other strings in that subset.

*University of Kent, Computer Science. COMP5000, Programming Assessment 3.*

## The problem

The input is a number `n` followed by `n` distinct, non-empty strings. The program counts the subsets in which one string equals the concatenation of all the other strings in the subset, each used exactly once. Letter case matters, and there are at most 15 strings.

## Example

Input:

```
7 away day mayday may way a awayday
```

Output:

```
4
```

The four subsets are `{away, a, way}`, `{mayday, may, day}`, `{awayday, away, day}` and `{awayday, a, way, day}`.

## Approach

The program uses **backtracking**:

1. Treat each string in turn as the *target* and mark it as used.
2. Build the target from left to right. At each position, try every unused string that matches the target at that point, mark it as used, and move on by its length.
3. If the position reaches the end of the target, the strings marked as used form a valid subset, so record it.
4. Unmark the string and try the next option (backtrack).

**Avoiding duplicates:** the same subset can be built in several orders, or from different starting targets. Each subset is stored as its used/unused pattern in a `HashSet`, so it is counted once. The answer is the size of that set.

**Why a string can only be used once:** the `used` array makes sure a string is never reused within one subset, and the target itself is marked as used so it can't be part of its own concatenation.

## Running the program

Requires Java (JDK 8 or later).

```
javac Main.java
echo "7 away day mayday may way a awayday" | java Main
```

## Files

- `Main.java`: the full solution
