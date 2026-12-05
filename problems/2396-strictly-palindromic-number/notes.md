## The task

A number `n` is *strictly palindromic* if it reads the same forwards and backwards in every base from 2 to `n − 2`.
Check it (`n ≥ 4`).

## Background

**Look at base `n − 2`.** There, `n = 1 · (n − 2) + 2`, so it is written `"12"`, which is not a palindrome. (For `n = 4`,
base 2 gives `"100"`, also not a palindrome.) So no number qualifies: the answer is always `false`.

## Approaches

### 1. In base n - 2, every n >= 4 is written '12', which is not a palindrome; so the answer is always false

**Complexity.** O(1).

<!-- code: always_false -->

## The general form

*Before computing, look for one case that settles the question.*

- 2396 Strictly Palindromic Number.
- 9 Palindrome Number.

## Edge cases

- `n = 4` (the smallest).

## Related problems

- 9.
