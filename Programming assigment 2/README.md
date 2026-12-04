# Second Nearest City

A Java command-line program that finds the second-nearest city to a central "Hub City", given a list of co-ordinates.

*University of Kent, Computer Science. COMP5000 Algorithms, 2026.*

## The problem

The input is a list of integer (x, y) co-ordinate pairs read from standard input. The first pair is Hub City, and each later pair is a numbered neighbouring city (City 1, City 2, and so on). The program outputs the **label** of the **second-nearest** city to Hub City. If two cities are the same distance away, the one that appears first in the list is treated as closer.

## Example

| Input | Output | Why |
|-------|--------|-----|
| `0 0 1 1 2 2 3 3 4 4 5 5` | `2` | City 1 is closest, City 2 is second closest |
| `9 -11 0 -1 2 0 3 -3 12 -8 10 -10 2 3` | `4` | City 5 is closest, City 4 is second closest |

## Approach

1. Read the hub co-ordinates, then read each remaining city one at a time.
2. Calculate the squared distance from the hub: (x₁ − x₂)² + (y₁ − y₂)².
3. Keep track of the closest and second-closest cities seen so far, along with their distances.
4. After the last city, print the label of the second closest.

**Why squared distances?** Comparing squared distances gives the same ordering as comparing real distances, because square root never changes which of two values is bigger. This avoids writing a square root function and avoids rounding errors that could create false ties.

Distances are stored as `long`, and only a single pass through the input is needed.

## Running the program

Requires Java (JDK 8 or later).

```
javac Main.java
echo "0 0 1 1 2 2 3 3 4 4 5 5" | java Main
```

## Files

- `Main.java`: the full solution
