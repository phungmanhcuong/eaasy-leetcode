## The task

A number has *sequential digits* if each digit is one more than the digit before (like 1234). Return, in
sorted order, all such numbers between `low` and `high` (inclusive, `low ≥ 10`).

## Background

**There are very few such numbers.** Each one is a stretch of the string `"123456789"`: for length 2 there
are 8, for length 3 there are 7, … for length 9 there is 1. In total only 36. So generate them all and keep
those in range: no need to scan up to 10⁹.

**Sorted for free.** List them by length, and within a length by starting digit. A shorter number is always
smaller, so the output is already sorted.

**Lesson.** When the valid answers are rare and easy to describe, **build the answers** instead of testing
every number in a range. Also in 967 (numbers with the same consecutive difference), 1215 (stepping
numbers), 906 (super palindromes).

## Approaches

### 1. Every such number is a window of the string 123456789; generate them by length and keep those in range

**Complexity.** O(1): 36 candidates.

<!-- code: windows_of_123456789 -->

## The general form

*Generate the few valid numbers instead of scanning a huge range.*

- 1291 Sequential Digits.
- 967 Numbers With Same Consecutive Differences.
- 1215 Stepping Numbers.
- 906 Super Palindromes.

## Edge cases

- No number in range.
- Bounds equal to a sequential number.
- The whole range.

## Related problems

- 967, 1215, 906.
