## The task

Job `i` has a difficulty and a profit. A worker can do any job whose difficulty is at most the worker's
ability; each worker does at most one job, and **a job may be done by many workers**. Return the maximum total
profit.

## Background

**Workers are independent.** Since jobs can be repeated, there is no competition: each worker simply takes
*the most profitable job among those they can do*. The problem is to answer, for many abilities `w`,

```text
best(w) = max { profit[i] : difficulty[i] ≤ w }
```

a **prefix maximum** over jobs sorted by difficulty.

**A harder job does not necessarily pay more.** So "the hardest job the worker can do" is wrong; the maximum
over **all** doable jobs is needed, which is what the running maximum provides.

**Approach 1: sort both sides, sweep.** Sort the jobs by difficulty and the workers by ability. As the
workers get stronger, the set of doable jobs only grows: advance a pointer through the jobs, keeping the best
profit seen so far. Each job and each worker is touched once after sorting.

**Approach 2: a table over the difficulty range.** Abilities are at most 10⁵: build `best[d]` for every
`d` (first the best profit at exactly `d`, then a prefix maximum) and look every worker up in O(1). No
sorting.

**Alternative.** Sort the jobs, compute prefix maxima, and **binary-search** each worker's ability:
O((n + m) log n), handy when workers arrive online.

**Pattern.** *Offline queries sorted by threshold + a pointer over items sorted by the same key* turns many
"best item under a limit" lookups into one linear sweep (2070 most beautiful item for each query, 1851,
2389).

## Approaches

### 1. Sort jobs by difficulty and workers by ability; sweep while keeping the best profit seen so far

**Complexity.** O(n log n + m log m) time.

**Choose it when** asked this question.

<!-- code: sorted_two_pointers -->

### 2. Table indexed by difficulty with the best profit at or below it (a prefix maximum)

**Complexity.** O(n + m + D) time and O(D) space for a difficulty range `D`.

**Choose it when** the range is small.

<!-- code: best_profit_by_difficulty -->

## The general form

*Best value among items whose key is at most a query threshold: sort + prefix maximum (+ pointer or binary
search).*

- 826 Most Profit Assigning Work.
- 2070 Most Beautiful Item for Each Query.
- 2389 Longest Subsequence With Limited Sum (prefix sums + binary search).
- 1235 Maximum Profit in Job Scheduling (prefix best with compatibility).
- 455 Assign Cookies (when each item can be used once: greedy matching instead).

## Edge cases

- A worker too weak for every job (profit 0).
- A hard job that pays less than an easy one.
- Several jobs with the same difficulty.
- All workers doing the same job.

## Related problems

- 2070 Most Beautiful Item for Each Query, 455 Assign Cookies, 2389.
