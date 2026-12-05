## The task

Start with score 1. Up to `k` times, choose a subarray you have not chosen before. In it, the number with the most different
prime factors is picked (the leftmost one on ties), and the score is multiplied by it. Return the largest score, modulo
10⁹ + 7.

## Background

**How often can each number be picked?** Number `i` is picked by a subarray when nothing in it beats `i`'s prime score: no
bigger score on either side, and no equal score to its left. A monotonic stack finds the nearest such blocker on each side.
Then the number of subarrays that pick `i` is `(i − left) · (right − i)`.

**Spend the `k` operations greedily.** Multiplying by a bigger number is always better. So sort the numbers from biggest to
smallest, and use each one as often as it can be picked, until `k` runs out. Use fast power for the repeated multiplication.

## Approaches

### 1. Find for each number how many subarrays pick it (it has the highest prime score, leftmost on ties) with a monotonic stack; then use the k operations on the biggest numbers first, each as often as it is picked

**Complexity.** O(n √V + n log n).

<!-- code: stack_counts_then_greedy -->

## The general form

*"In how many subarrays is this item the chosen one?": nearest blockers on both sides with a monotonic stack.*

- 2818 Apply Operations to Maximize Score.
- 907 Sum of Subarray Minimums.

## Edge cases

- `k` larger than any single count (several numbers are used).
- Ties in prime score (the leftmost wins).

## Related problems

- 907.
