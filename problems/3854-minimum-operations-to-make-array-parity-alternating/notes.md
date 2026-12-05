## The task

One operation adds or subtracts 1 from one number. Make neighbouring numbers have different parity (odd/even) with the fewest operations. Among the
arrays reachable with that fewest number, return the smallest possible max − min too.

## Background

**Two patterns.** A parity-alternating array is either even, odd, even, … or odd, even, odd, …. A number with the wrong parity for the pattern needs
exactly one operation (+1 or −1); a number with the right parity needs none (any change would cost at least 2). So the fewest operations is the
smaller count of wrong numbers over the two patterns. If both patterns tie, try both.

**Up or down?** Only the moved numbers have a choice. If a smaller moved number goes down while a larger one goes up, swapping their choices keeps both
inside the old span, so it never hurts. So, after sorting the moved numbers, some prefix goes up and the rest go down. Try every split point.

## Approaches

### 1. Only two parity patterns exist; each number with the wrong parity costs exactly 1 (move it up or down), so pick the pattern(s) with fewer wrong numbers; to shrink max - min, sort the numbers that must move and try every split where the smaller ones go up and the larger ones go down

**Complexity.** O(n log n).

<!-- code: patterns_and_split -->

## The general form

*Each item moves a fixed step up or down, and you want a tight span: smaller items up, larger items down, try every split.*

- 3854 Minimum Operations to Make Array Parity Alternating.
- 910 Smallest Range II.

## Edge cases

- One number (`[0, 0]`).
- Negative numbers (parity still works with `x & 1`).

## Related problems

- 910.
