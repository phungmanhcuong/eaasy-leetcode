## The task

Write `n`, `2n` and `3n` one after another. Is the result exactly the digits 1 to 9, each used once (no 0)?

## Background

**Build the string and check it.** It must have 9 characters, and sorting it must give `123456789`.

## Approaches

### 1. Write n, 2n and 3n next to each other; the result must be 9 digits long, use 1 to 9 once each, and contain no 0

**Complexity.** O(1).

<!-- code: join_and_check -->

## The general form

*Digit puzzles: build the string, then check its letters.*

- 2729 Check if The Number is Fascinating.
- 2283 Check if Number Has Equal Digit Count and Digit Value.

## Edge cases

- A zero digit.

## Related problems

- 2283.
