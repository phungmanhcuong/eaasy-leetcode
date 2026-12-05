## The task

One operation adds or subtracts 1. Make every number at an even index have remainder `x` mod `k`, and every number at an odd index have remainder `y`,
for some `x ≠ y`. Return the fewest operations.

## Background

**One number at a time.** To move a number with remainder `h` to remainder `r`, go up or down, whichever is shorter: `min(|h − r|, k − |h − r|)`
steps. Here remainders wrap around, so going down from remainder 0 reaches remainder `k − 1`.

**Try all pairs.** Add up these costs for every target remainder, separately for even and odd indices. Then try every pair `x ≠ y`. `k ≤ 100`, so
there are at most 10,000 pairs.

## Approaches

### 1. For every remainder r, add up the cost of moving each even-index number to remainder r (the shorter way around, up or down), and the same for odd indices; then try every pair of different remainders

**Complexity.** O(n · k + k²).

<!-- code: cost_per_remainder -->

## The general form

*Two groups that need different targets: cost per target for each group, then the best pair of different targets.*

- 3937 Minimum Operations to Make Array Modulo Alternating I.
- 2170 Minimum Operations to Make the Array Alternating.

## Edge cases

- One number (no odd index; any `y ≠ x` works for free).

## Related problems

- 2170.
