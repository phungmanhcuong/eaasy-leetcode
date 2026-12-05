## The task

`n` different binary strings each have length `n`. Return any binary string of length `n` that is **not** in the
list.

## Background

**Flip the diagonal (Cantor's trick).** Make bit `i` of the answer the opposite of bit `i` of string `i`. Then the
answer differs from string 0 at position 0, from string 1 at position 1, and so on: it differs from every string.

**Checking.** Any missing string is accepted.

## Approaches

### 1. Build the answer so its i-th bit differs from the i-th bit of the i-th string; then it differs from every string

**Complexity.** O(n).

<!-- code: flip_diagonal -->

## The general form

*Build something guaranteed to differ from every item in a list: change one position per item.*

- 1980 Find Unique Binary String.
- 268 Missing Number.

## Edge cases

- `n = 1`.

## Related problems

- 268.
