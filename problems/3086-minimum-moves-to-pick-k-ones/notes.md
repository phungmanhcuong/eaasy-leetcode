## The task

The array has 0s and 1s. Alice stands at a spot of her choice and picks up a 1 there for free. Then each move is one of:

- turn a 0 into a 1 (at most `maxChanges` times);
- swap a 1 with a neighbouring 0; if the 1 lands on Alice's spot, she picks it up.

Return the fewest moves to pick up `k` ones.

## Background

**What each one costs.** A real 1 at distance `d` from Alice costs `d` moves. A made-up 1 is created next to Alice and moved in: 2 moves.
So:

- the 1 under Alice: 0; the 1s right next to her: 1 each;
- every other real 1 costs at least 2, so a made-up 1 (cost 2) is never worse.

**Case 1: enough made-up ones.** Use the best run of up to 3 ones (costs 0 + 1 + 1) and make up the rest at 2 each.

**Case 2: not enough.** We must walk `k − maxChanges` real ones to Alice, and use all made-up ones. The cheapest real ones form a block of
neighbouring ones in the list of positions, with Alice at its middle (the median). Prefix sums give each block's total distance in O(1).

## Approaches

### 1. Ones right at Alice cost 0 or 1, a made-up one costs 2, a real one costs its distance; if made-up ones can cover what the up-to-3 nearby ones cannot, use them; otherwise collect k - maxChanges real ones as a block of neighbours around a median (cheapest with prefix sums) and add 2 per made-up one

**Complexity.** O(n).

<!-- code: changes_or_window -->

## The general form

*Gather items to one spot: the best spot is the median of a block of neighbouring items; prefix sums give the cost.*

- 3086 Minimum Moves to Pick K Ones.
- 1703 Minimum Adjacent Swaps for K Consecutive Ones.

## Edge cases

- No real ones (only made-up ones).
- `maxChanges = 0` (only real ones).

## Related problems

- 1703.
