## The task

The board starts with `n`. Each day, for every number `x` on the board, every `i` from 1 to `n` with `x mod i = 1` is added.
After a very long time, how many different numbers are on the board?

## Background

**Each number brings the one below it.** For `x ≥ 3`, `x mod (x − 1) = 1`, so `x − 1` gets added. Starting from `n`, the
numbers `n − 1, n − 2, …, 2` all appear. The number 1 never appears (nothing mod 1 is 1). So the answer is `n − 1`, except
`n = 1`, where the board just holds 1.

## Approaches

### 1. From n, the number n - 1 appears (n mod (n - 1) = 1), then n - 2, and so on down to 2; so every number from 2 to n ends up on the board: n - 1 numbers (just 1 if n = 1)

**Complexity.** O(1).

<!-- code: n_minus_one -->

## The general form

*Look for a chain reaction before simulating.*

- 2549 Count Distinct Numbers on Board.
- 2396 Strictly Palindromic Number.

## Edge cases

- `n = 1`.

## Related problems

- 2396.
