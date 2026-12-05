## The task

Split a string of digits into a **Fibonacci-like sequence** of at least three non-negative integers (each the
sum of the previous two), each fitting in a signed 32-bit integer, with no extra leading zeros (the number 0
itself is allowed). Return any such split, or `[]`.

## Background

**The first two numbers determine everything.** Once `f₀` and `f₁` are chosen, `f₂ = f₀ + f₁`, `f₃`, … are
forced. So the search space is only the pair of cut positions for the first two numbers: at most 10 digits
each (32-bit limit), i.e. at most 100 candidates. For each candidate, walk through the rest of the string
checking that the forced next number appears as the next digits.

This turns an apparently exponential "where to cut" problem into a quadratic enumeration followed by a linear
verification. The same observation solves 306 (Additive Number, which only asks whether a split exists and has
no size limit: use big integers or string addition).

**The rules that make solutions fail:**

- **Leading zeros.** A piece may start with `0` only if it *is* `0`: when a piece starts with `0`, try the
  one-digit piece and stop extending.
- **32-bit limit.** Each number must be ≤ 2³¹ − 1; compute sums in 64 bits (or Python integers) and reject
  larger values, including the forced sums.
- **At least three numbers.**
- The whole string must be consumed.

**Generic backtracking** reaches the same search by extending the sequence piece by piece: with fewer than two
numbers any piece is allowed; afterwards the piece must equal the required sum, so "too small → take more
digits; too large → stop" prunes the loop to at most one viable continuation.

**Checking.** More than one split can be valid for some inputs, so the tests verify the properties (and that
`[]` is returned only when no split exists, which the checker determines by the same enumeration).

## Approaches

### 1. Choose the first two numbers; every later number is forced and only has to be matched

**Complexity.** O(10 · 10 · n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: fix_first_two -->

### 2. Generic backtracking: extend the sequence one number at a time

**Complexity.** The same effective bound thanks to the pruning.

**Choose it when** the same skeleton should cover variations of the rule.

<!-- code: backtracking -->

## The general form

See [problem 816](../0816-ambiguous-coordinates/README.md): restore separators by enumerating cut positions and
validating pieces.

- 842 Split Array into Fibonacci Sequence, 306 Additive Number.
- 93 Restore IP Addresses (four pieces, each 0-255).
- 1849 Splitting a String Into Descending Consecutive Values (the first piece determines the rest).
- 131 Palindrome Partitioning (every piece a palindrome).
- 2698 Find the Punishment Number of an Integer.

## Edge cases

- Pieces with leading zeros; the valid piece `0`.
- Sums beyond 2³¹ − 1.
- Fewer than three numbers possible.
- A split that matches a prefix but leaves digits over.

## Related problems

- 306 Additive Number, 93 Restore IP Addresses, 1849, 873 Length of Longest Fibonacci Subsequence.
