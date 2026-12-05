## The task

Partition the array into **at most `k`** non-empty contiguous groups. The score is the **sum of the averages**
of the groups. Return the maximum score.

## Background

**The partition-DP template.** For "split a sequence into (at most) k contiguous pieces optimising a sum of
piece costs", define

```text
best[g][i] = best score for the first i elements using at most g groups
best[g][i] = max over j < i of   best[g−1][j] + cost(j, i)          (the last group is elements j … i−1)
```

Here `cost(j, i) = (prefix[i] − prefix[j]) / (i − j)`, available in O(1) from **prefix sums**. The table has
`k·n` states and each takes O(n): O(k·n²), fine for n ≤ 100.

**"At most k" versus "exactly k".** Splitting a group never lowers the score (the average of a group is at
most the larger of the averages of its two parts, weighted… more precisely the sum of the two parts' averages
is at least the whole group's average), so using all `k` groups is optimal whenever `k ≤ n`. The DP nevertheless
keeps "at most" by initialising each round from the previous one (in the one-array version, `best[i]` keeps its
old value unless a better split is found).

**One array.** Round `g` only reads round `g − 1`: iterate `i` **downwards** so that `best[j]` for `j < i` has
not yet been overwritten in this round (the 0/1-knapsack order).

**Why greedy fails.** Isolating the largest elements as singletons is tempting (`[9, 1, 2, 3, 9]` → `[9]`,
`[1, 2, 3]`, `[9]`), but in general the best cuts depend on the whole arrangement; the DP weighs all cut
positions.

**Family.** 410 (minimise the largest group sum: binary search or the same DP), 1043 (groups of length ≤ k
replaced by their maximum), 1335 (job schedule difficulty), 132 (palindrome cuts): all `best[i] = opt over j of
best[j] + cost(j, i)`.

## Approaches

### 1. DP over (number of groups, prefix length), trying every position of the last cut

**Complexity.** O(k·n²) time, O(n) space.

**Choose it when** asked this question.

<!-- code: partition_dp -->

### 2. Top-down: choose the first group, then solve the rest with one group fewer

**Complexity.** O(k·n²) time, O(k·n) space.

**Choose it when** deriving the recurrence.

<!-- code: memo_first_group -->

## The general form

*Split a sequence into k contiguous groups: `best[g][i] = opt_j best[g−1][j] + cost(j, i)`.*

| Problem | Cost of a group | Objective |
|---|---|---|
| 813 Largest Sum of Averages | its average | maximise the sum |
| 410 Split Array Largest Sum | its sum | minimise the maximum |
| 1335 Minimum Difficulty of a Job Schedule | its maximum | minimise the sum |
| 1043 Partition Array for Maximum Sum | max × length (length ≤ k) | maximise the sum |
| 132 Palindrome Partitioning II | 1 if a palindrome | minimise the count |

## Edge cases

- `k = 1` (the plain average).
- `k = n` (the sum of all elements).
- A single element.
- Large values at the ends (singletons there).

## Related problems

- 410 Split Array Largest Sum, 1335, 1043 Partition Array for Maximum Sum, 132.
