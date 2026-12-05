## The task

Return the shortest string that contains `a`, `b` and `c` as substrings. If there are several, return the alphabetically
smallest.

## Background

**Three strings, six orders.** Try every order. Join the strings one after another:

- If the next string is already inside, skip it.
- Otherwise overlap it with the end of what we have as much as possible.

Keep the shortest result, and among equal lengths the smallest. The strings have at most 100 letters, so this is fast.

## Approaches

### 1. Try all 6 orders of the three strings; join them one by one, skipping a string already inside and otherwise overlapping as much as possible; keep the shortest result, then the alphabetically smallest

**Complexity.** O(6 · L²).

<!-- code: six_orders -->

## The general form

*Shortest superstring of a few strings: try every order with maximum overlaps.*

- 2800 Shortest String That Contains Three Strings.
- 943 Find the Shortest Superstring.

## Edge cases

- One string inside another.
- All three equal.

## Related problems

- 943.
