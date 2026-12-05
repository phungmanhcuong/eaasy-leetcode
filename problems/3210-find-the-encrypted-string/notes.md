## The task

Replace each letter `s[i]` with the letter `k` places after it in the string (wrapping around). Return the result.

## Background

**That is a rotation.** Position `i` gets `s[(i + k) % n]`, which is the string rotated left by `k`.

## Approaches

### 1. Each letter is replaced by the letter k places after it (wrapping around), which is the string rotated left by k

**Complexity.** O(n).

<!-- code: rotate_left -->

## The general form

*"Take the item k places later, wrapping": a rotation.*

- 3210 Find the Encrypted String.
- 796 Rotate String.

## Edge cases

- `k` bigger than the length.

## Related problems

- 796.
