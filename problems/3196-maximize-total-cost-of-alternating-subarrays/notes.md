## The task

Cut the array into pieces. A piece `nums[l..r]` is worth `nums[l] − nums[l+1] + nums[l+2] − …`. Return the largest total worth.

## Background

**Think about the sign each number gets.** Inside a piece the signs alternate `+, −, +, …`, and every piece starts with `+`. So:

- a number can get `+` after anything (start a new piece here, or continue after a `−`);
- a number can get `−` only right after a `+` (same piece).

Keep the best total for each of the two signs of the current number.

## Approaches

### 1. Inside a piece the signs go +, -, +, ...; a new piece always starts with +; keep the best total when the current number got + and when it got -; a + can follow anything, a - only follows a +

**Complexity.** O(n).

<!-- code: sign_dp -->

## The general form

*Choose a sign per item with a rule between neighbours: DP with one state per sign.*

- 3196 Maximize Total Cost of Alternating Subarrays.
- 1911 Maximum Alternating Subsequence Sum.

## Edge cases

- One number.

## Related problems

- 1911.
