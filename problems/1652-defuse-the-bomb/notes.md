## The task

The numbers sit in a circle. Replace each number by the sum of the next `k` numbers (if `k > 0`), the
previous `|k|` numbers (if `k < 0`), or 0 (if `k = 0`). All replacements use the original numbers.

## Background

**Just add them up, wrapping around.** Index `j` in the circle is `j mod n` (taking care that the result is
not negative for indexes below 0). With `n ≤ 100`, adding up to 99 numbers for each position is fine.

**Faster:** a sliding window: moving one step adds one number and removes another.

## Approaches

### 1. For each position add up the next k (or previous |k|) numbers, wrapping around the end

**Complexity.** O(n · |k|).

<!-- code: sum_neighbours -->

## The general form

*Circular arrays: use `index mod n`, or copy the array twice.*

- 1652 Defuse the Bomb.
- 503 Next Greater Element II.

## Edge cases

- `k = 0` (all zeros).
- Negative `k`.

## Related problems

- 503.
