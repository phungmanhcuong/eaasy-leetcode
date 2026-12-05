## The task

Return the largest number with at most `n` digits whose digits add up to `s`, or −1.

## Background

**More digits, then bigger digits first.** A number with more digits is bigger, so use all `n` (unless `s = 0`, which gives 0 anyway). Then the leftmost
digit matters most, so put as big a digit as possible there, and so on: `min(9, what is left)` each time. If `s > 9n`, no number works.

## Approaches

### 1. Use all n digits and put the biggest digit possible in front each time (min(9, what is left)); if 9n is less than s, it cannot be done

**Complexity.** O(n).

<!-- code: nines_first -->

## The general form

*Largest number under a digit-sum rule: greedy from the leftmost digit.*

- 4000 Largest Integer With Given Digit Sum.
- 1323 Maximum 69 Number.

## Edge cases

- `s = 0` (the answer is 0).
- `s > 9n` (−1).

## Related problems

- 1323.
