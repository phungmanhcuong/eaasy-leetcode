## The task

Alice starts with 0 points and keeps drawing while she has **fewer than `k`** points; each draw adds a uniform
random integer from `1 … maxPts`. Return the probability that her final score is **at most `n`**.

## Background

**The probability of reaching each score.** Let `prob[i]` be the probability that the score is exactly `i` at
some point. Score `i` is reached from a score `j` by drawing `i − j`, which requires
`1 ≤ i − j ≤ maxPts` **and `j < k`** (otherwise the game had already stopped):

```text
prob[0] = 1
prob[i] = (1 / maxPts) · Σ prob[j]     over  j in [i − maxPts, i − 1]  with  j < k
answer  = Σ prob[i]                    over  k ≤ i ≤ n          (the scores at which the game ends within n)
```

**The sum is a sliding window.** Consecutive `i` share all but two terms, so keep a running sum:

- after computing `prob[i]`, **add** it to the window if `i < k` (it can be a predecessor);
- **remove** `prob[i − maxPts]` once it is too far back.

O(n) instead of O(n · maxPts). This "DP whose transition is the sum of a contiguous block of earlier states"
is the same optimisation as in 629 (inverse pairs), 1155 and 2466.

**Shortcuts.** If `k = 0` no card is drawn (probability 1). The largest final score is `k − 1 + maxPts`; if `n`
is at least that, every outcome qualifies (probability 1).

**Why not a top-down "probability of winning from score x"?** It works too (`win(x)` = average of the next
`maxPts` values, 1 or 0 at terminal scores) and has the same window structure, scanned from high scores down.

## Approaches

### 1. dp[i] = (sum of the previous maxPts probabilities that can still draw) / maxPts, kept as a running window sum

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: sliding_window_dp -->

### 2. The same recurrence summing the window explicitly

**Complexity.** O(n · maxPts) time (marked slow); the recurrence as derived.

<!-- code: direct_sum_dp -->

## The general form

See the table in [problem 629](../0629-k-inverse-pairs-array/README.md): transitions that sum a contiguous
range of earlier states.

- 837 New 21 Game (probabilities; window of `maxPts`).
- 1155 Number of Dice Rolls With Target Sum.
- 2466 Count Ways To Build Good Strings.
- 808 Soup Servings, 688 Knight Probability (other probability DPs).
- 1340, 1696 Jump Game VI (window maximum instead of window sum: monotonic deque).

## Edge cases

- `k = 0` (no draw).
- `n ≥ k − 1 + maxPts` (certain).
- `maxPts = 1` (deterministic).
- `n = k` (only the exact landing on `k` counts).

## Related problems

- 808 Soup Servings, 1155 Number of Dice Rolls With Target Sum, 629, 1696 Jump Game VI.
