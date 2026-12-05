## The task

Reverse either the first `k` characters or the last `k` characters of `s`, for some `k` from 1 to `n`, exactly once. Return the smallest possible
result in dictionary order.

## Background

**Only `2n` choices.** With `n ≤ 1000`, build each result and keep the smallest.

## Approaches

### 1. Try reversing every prefix and every suffix (2n choices) and keep the smallest resulting string

**Complexity.** O(n²).

<!-- code: try_all_reversals -->

## The general form

*Few choices: build each result and compare.*

- 3722 Lexicographically Smallest String After Reverse.
- 2000 Reverse Prefix of Word.

## Edge cases

- `k = 1` (no change).

## Related problems

- 2000.
