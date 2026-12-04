# Integer Root Finder (Binary Search)

A Java command-line program that finds the integer part of the solution to x⁴ + x = y, using binary search instead of any built-in power or root functions.

*University of Kent, Computer Science. COMP5000 Algorithms, 2026.*

## The problem

Given an integer `y` read from standard input, the program finds the value `x` such that:

```
f(x) = x⁴ + x = y
```

It then prints `⌊x⌋`, the value of `x` rounded down to the nearest integer. The input is guaranteed to be between 2 and 9,223,372,036,854,775,807 (the maximum value of a Java `long`).

The task was to solve this without `Math.pow()` or `Math.sqrt()`.

## Example

| Input  | Output | Why |
|--------|--------|-----|
| `630`  | `5`    | 5⁴ + 5 = 630 |
| `2847` | `7`    | 7⁴ + 7 = 2408 and 8⁴ + 8 = 4104, so the answer rounds down to 7 |

## Approach

The function f(x) = x⁴ + x is **monotonically increasing**: as x gets bigger, f(x) always gets bigger. This means the answer can be found by **binary search**:

1. Start with a search range from `min = 1` to `max = 55108`.
2. Take the midpoint and calculate f(mid).
3. If f(mid) ≤ y, the answer is at mid or higher, so move `min` up. Otherwise, move `max` down.
4. Repeat until the range is empty.
5. The answer is `min - 1`, the largest integer whose f value does not exceed y.

Because each step halves the search range, the program needs only around 16 iterations, however large the input is.

**Choice of upper bound:** `55108` is roughly the largest x for which x⁴ + x still fits inside a Java `long`. Using this as the maximum keeps the calculation safe from overflow while still covering every valid input.

## Running the program

Requires Java (JDK 8 or later).

```
javac Main.java
java Main
```

Then type an integer and press Enter, or pipe it in:

```
echo 630 | java Main
```

## Files

- `Main.java`: the full solution
