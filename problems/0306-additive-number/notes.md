## The task

A string of digits is an *additive number* if it can be split into a sequence of at least three numbers in which
every number from the third on is the sum of the two before it. Numbers may not have leading zeros (the single
digit `0` is fine). Decide whether the given string is additive.

## Background

**Only two choices are free.** A sequence defined by "each term is the sum of the previous two" is completely
determined by its **first two terms**. So the search space is not "all ways to cut the string" (exponential) but
"all ways to choose where the first and the second number end": O(n²) pairs. For each pair the rest is a
**verification**, not a search: compute the next sum, check that the string continues with exactly those digits,
advance, repeat.

Spotting that a seemingly combinatorial problem has only a few genuinely free decisions, and that everything
after them is forced, is the idea to take away (compare problem 842, which returns the sequence, and problem 93,
where four pieces each have three possible lengths).

**The rules that cause wrong answers.**

- **Leading zeros.** A number with more than one digit may not start with `0`. If the first number starts with
  `0` it can only be `"0"`; the same for the second. Later numbers are produced by addition and never have
  leading zeros, so the string comparison takes care of them: `1 + 2 = 3` is the text `"3"`, never `"03"`.
- **At least three numbers.** The two loops must leave at least one character after the second number, so the
  verification loop always matches at least one sum.
- **Overflow.** The string can have 35 digits: terms exceed 64 bits. The follow-up asks exactly this. Compare
  **text with text**: add the two numbers as decimal strings (problem 415) and test `startsWith`. Python's
  integers are unbounded, so there the addition is ordinary arithmetic.

**A useful bound.** The sum has at least as many digits as the larger addend, so the first two numbers can use
at most about two thirds of the string; pruning with this is optional at these sizes.

## Approaches

### 1. Choose the first two numbers; the rest of the string is then forced

**Complexity.** O(n²) choices, each verified in O(n): O(n³) with n ≤ 35.

<!-- code: try_first_two -->

## The general form

*Split a digit string into numbers that satisfy a recurrence:* enumerate the free prefix, verify the rest.

- 306 Additive Number (decide), 842 Split Array into Fibonacci Sequence (return it; terms must fit in 32 bits).
- 1849 Splitting a String Into Descending Consecutive Values: only the **first** number is free.
- 2522 / 1416-style partitions with a bound on each piece: a DP over positions (problem 91's family).
- 93 Restore IP Addresses, 131 Palindrome Partitioning: every piece is a free choice: backtracking.

## Edge cases

- Fewer than three digits.
- Zeros: `"000"` is valid, `"0235813"` is not (the first number would be `0`, then `2`, then `3 ≠ 5`…).
- A sum with more digits than both addends (`999 + 1 = 1000`).
- Terms too large for 64-bit integers.

## Related problems

- 842 Split Array into Fibonacci Sequence, 415 Add Strings, 93 Restore IP Addresses, 1849.
