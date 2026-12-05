## The task

Turn `n` into 0 using two kinds of moves:

1. flip the lowest bit (bit 0);
2. flip bit `i` if bit `i − 1` is 1 and every bit below `i − 1` is 0.

Return the fewest moves.

## Background

**These moves walk the Gray code.** The *Gray code* lists all numbers so that each one differs from the next
in exactly one bit: 0, 1, 3, 2, 6, 7, 5, 4, … The two moves above are exactly the steps of that list
(forwards or backwards). So the fewest moves from `n` to 0 is simply **`n`'s position in the Gray code
list**.

**Finding the position.** The Gray code of position `p` is `p XOR (p >> 1)`. Undoing that gives

```text
position = n XOR (n >> 1) XOR (n >> 2) XOR …
```

For example `n = 3`: `3 XOR 1 = 2`, so 2 moves (3 → 1 → 0).

**Another way to see it.** Clearing only the top bit `2^k` takes `2^(k+1) − 1` moves, and the bits below
alternately add or subtract. The XOR formula above computes the same thing.

## Approaches

### 1. The allowed moves walk the Gray code sequence, so the answer is n's position in that sequence: XOR of n, n >> 1, n >> 2, …

**Complexity.** O(log n).

<!-- code: gray_inverse -->

## The general form

*Moves that change one bit under a rule: check whether they trace the Gray code.*

- 1611 Minimum One Bit Operations to Make Integers Zero.
- 89 Gray Code.

## Edge cases

- `n = 0` (0 moves).
- A power of two (the longest walk for its size).

## Related problems

- 89.
