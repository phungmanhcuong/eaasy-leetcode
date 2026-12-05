## The task

Return the length of the longest **strictly increasing subsequence** of an array (elements in their original
order, not necessarily adjacent). The follow-up asks for O(n log n).

## Background

**The O(n²) dynamic program: "best ending here".** As in problem 53, index the candidates by where they end. Let
`best[i]` be the length of the longest increasing subsequence that **ends at index `i`**. Its previous element is
some earlier, smaller value:

```text
best[i] = 1 + max( best[j]  for j < i with nums[j] < nums[i] ),   or 1 if there is no such j
```

The answer is the maximum over all `i` (the subsequence may end anywhere). Two nested loops.

**The O(n log n) idea: keep only what can still matter.** Among all increasing subsequences of a given length,
the one with the **smallest last element** is the most useful: anything that can extend another one can extend
it too. So keep, for every length `k`, just that smallest tail:

```text
tails[k] = the smallest possible last value of an increasing subsequence of length k + 1
```

This array is **strictly increasing** (a subsequence of length k + 1 contains one of length k with a smaller
tail), so it can be binary searched. For each new value `x`, find the first tail `≥ x`:

- there is none: `x` extends the longest subsequence: append it;
- otherwise: **replace** that tail with `x`: a subsequence of that length with a smaller end now exists.

The answer is the length of `tails`.

```text
nums:   10  9  2  5  3  7  101  18
tails:  10 | 9 | 2 | 2 5 | 2 3 | 2 3 7 | 2 3 7 101 | 2 3 7 18        → 4
```

**`tails` is not a subsequence of the input.** Its entries come from different subsequences; only its *length*
is meaningful. To recover an actual longest subsequence, store for each element the index of its predecessor
at the time it is placed.

**Strict or non-strict.** Searching for the first tail `≥ x` (`bisect_left`) gives strictly increasing; searching
for the first tail `> x` (`bisect_right`) gives non-decreasing. The whole difference is one comparison.

**Patience sorting.** The same process, told with cards: deal the values onto piles, each card on the leftmost
pile whose top is ≥ it, or on a new pile; the number of piles is the answer.

## Approaches

### 1. Smallest possible tail for each length, updated by binary search

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** the follow-up is asked; it is the standard solution.

<!-- code: tails_binary_search -->

### 2. Longest increasing subsequence ending at each index

**Complexity.** O(n²) time, O(n) space (n ≤ 2500: about three million steps).

**Choose it when** deriving the solution, or when the DP must carry more than a length (counts in 673, the chain
itself in 368).

<!-- code: dp_quadratic -->

## The general form

*Longest chain under an order that respects position:* the same two methods.

| Problem | Chain condition / twist |
|---|---|
| 300 Longest Increasing Subsequence | strictly increasing values |
| 673 Number of Longest Increasing Subsequence | count the optimal chains (O(n²) DP, or a Fenwick tree) |
| 354 Russian Doll Envelopes | two dimensions: sort by one, LIS on the other (ties sorted descending) |
| 1964 Find the Longest Valid Obstacle Course at Each Position | non-decreasing: `bisect_right`; report the length at each index |
| 334 Increasing Triplet Subsequence | is the LIS at least 3: two variables suffice |
| 1143 Longest Common Subsequence | LCS reduces to LIS when one sequence has distinct values |
| 646 Maximum Length of Pair Chain, 435 | intervals: a greedy by end time works |

## Edge cases

- All elements equal (the answer is 1 for the strict version).
- Strictly decreasing input.
- A late small value (it replaces a tail and must not shorten the result).
- A single element.

## Related problems

- 673 Number of Longest Increasing Subsequence, 354 Russian Doll Envelopes, 334 Increasing Triplet Subsequence,
  1143 Longest Common Subsequence.
