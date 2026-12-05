## The task

Jobs must be done in the given order over exactly `d` days, at least one job per day. A day's difficulty is
its hardest job. Return the least total difficulty, or −1 if there are fewer jobs than days.

## Background

**Each day is a run of consecutive jobs.** So the plan is a split of the job list into `d` pieces, and each
piece costs its largest number.

**DP: decide the last day.** Let `best[day][i]` be the least total for the first `i` jobs in `day` days. The
last day does some run of jobs ending at job `i`:

```text
best[day][i] = min over j of  best[day − 1][j − 1] + max(jobs j … i)
```

Walk `j` backwards from `i`, updating the running maximum, so each piece costs O(1) to extend.

**Size.** `n ≤ 300`, `d ≤ 10`: about 10 · 300² = 900,000 steps.

**Related "split into k pieces" problems:** 410 (split array largest sum), 1278 (palindrome pieces), 813
(largest sum of averages), 1043.

## Approaches

### 1. best[day][i] = least difficulty to finish the first i jobs in that many days; the last day takes a run of jobs and costs its hardest job

**Complexity.** O(d · n²) time, O(n) space.

<!-- code: dp_days_and_prefix -->

## The general form

*Split a sequence into exactly k consecutive parts: DP over (parts used, prefix length).*

- 1335 Minimum Difficulty of a Job Schedule.
- 1278 Palindrome Partitioning III.
- 410 Split Array Largest Sum.
- 813 Largest Sum of Averages.

## Edge cases

- Fewer jobs than days (−1).
- One day (the hardest job).
- As many days as jobs (the sum of all jobs).

## Related problems

- 1278, 410, 813.
