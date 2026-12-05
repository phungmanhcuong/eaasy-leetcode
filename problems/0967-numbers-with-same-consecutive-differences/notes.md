## The task

Return all `n`-digit non-negative integers (no leading zeros) in which every two consecutive digits differ by
exactly `k`. Any order.

## Background

**Generate, do not filter.** There are `9 · 10ⁿ⁻¹` candidates but at most `9 · 2ⁿ⁻¹` answers: each digit
leaves at most two choices for the next (`last + k` and `last − k`). Build the numbers digit by digit:

```text
level 1: 1 … 9
next level: for each number x with last digit d: append d + k (if ≤ 9) and d − k (if ≥ 0)
```

Level by level (BFS) or depth-first: the same tree of partial numbers.

**Two details.**

- **`k = 0`**: `d + k` and `d − k` coincide; add the digit once, or the output contains duplicates.
- **Leading zero**: start from 1-9 only. (Zero may appear in later positions.)

**Pattern.** *Enumerate objects defined by a local rule by extending valid prefixes*, so only valid
candidates are ever constructed: 17 (letter combinations), 22 (parentheses), 1215 (stepping numbers: the same
with `k = 1` and a range), 386 (lexical order), 784.

## Approaches

### 1. Start from the digits 1-9 and append last + k and last - k, n - 1 times

**Complexity.** O(2ⁿ) numbers generated, each in O(1).

<!-- code: extend_digit_by_digit -->

## The general form

*Construct all sequences satisfying a rule between neighbours: extend prefixes (BFS / DFS).*

- 967 Numbers With Same Consecutive Differences.
- 1215 Stepping Numbers, 2801 Count Stepping Numbers in Range (count by digit DP).
- 22 Generate Parentheses, 17 Letter Combinations of a Phone Number.
- 935 Knight Dialer (count instead of list).
- 1291 Sequential Digits.

## Edge cases

- `k = 0` (repdigits, no duplicates).
- `k = 9` (only 9 → 0 → 9 …).
- Digits where only one of the two neighbours exists.

## Related problems

- 1215 Stepping Numbers, 1291 Sequential Digits, 22 Generate Parentheses.
