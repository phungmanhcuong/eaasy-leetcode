## The task

Count the sub-multisets of `nums` whose sum is between `l` and `r`. Equal numbers are not told apart (taking "one of the two
2s" counts once). Answer modulo 10⁹ + 7.

## Background

**A counting knapsack, grouped by value.** For each value `v` that appears `c` times, we may take it 0 to `c` times. So the new
count for sum `s` is:

```text
new[s] = old[s] + old[s - v] + old[s - 2v] + ... + old[s - c·v]
```

**Make each update O(1).** This is a sliding sum along steps of `v`: `new[s] = new[s − v] + old[s] − old[s − (c + 1)v]`.

**Why it is fast.** The total of all numbers is at most 2 · 10⁴, so there are at most about 200 different non-zero values. Each
takes one pass over the sums.

**Zeros.** They do not change the sum. Each zero count gives `zeros + 1` choices, so multiply at the end.

## Approaches

### 1. Group equal values; for a value v that appears c times, the new count for sum s adds up the old counts at s, s - v, ..., s - c*v; a running sum per step of v makes each update O(1); zeros multiply the answer by (zeros + 1)

**Complexity.** O(√S · S) for total `S`.

<!-- code: sliding_sums -->

## The general form

*Knapsack where each item can be used up to c times: a sliding sum along steps of the item's size.*

- 2902 Count of Sub-Multisets With Bounded Sum.
- 518 Coin Change II.

## Edge cases

- Zeros (they multiply the count).
- `l = 0` (the empty multiset counts).

## Related problems

- 518.
