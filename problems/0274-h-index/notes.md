## The task

Given the citation counts of a researcher's papers, return the **h-index**: the largest `h` such that at least
`h` papers have at least `h` citations each.

## Background

**A picture.** Sort the citation counts in descending order and plot them as a falling staircase; the h-index is
the side of the largest square that fits under the staircase (the Durfee square of a partition):

```text
citations sorted:  6 5 3 1 0
rank:              1 2 3 4 5
                   6≥1 5≥2 3≥3 1<4        → h = 3
```

**From the sorted order:** the paper of rank `r` (1-based, most cited first) supports `h ≥ r` exactly when its
count is at least `r`. As `r` grows the counts fall, so the condition holds for a prefix of the ranks: the
h-index is the last rank at which it holds. One scan after an O(n log n) sort; with the array already sorted the
last such rank can be found by binary search (problem 275).

**Without sorting: the answer is at most n.** The h-index can never exceed the number of papers, so a paper with
1000 citations and one with `n` citations are indistinguishable for this purpose. **Cap every count at `n`** and
the values lie in 0 … n: a **counting sort** domain. Count the papers per (capped) citation number, then walk
`h` downwards from `n`, accumulating "papers with at least `h` citations"; the first `h` with `papers ≥ h` is
the answer.

Noticing that an unbounded key is only ever compared against a small bound, and clamping it to get a counting
solution, is the reusable step (compare problem 41, where values outside 1 … n were irrelevant).

**Monotonicity.** "At least `h` papers have at least `h` citations" is true for small `h` and false for large
`h`: a monotone predicate, which is why both "scan until it fails" and binary search apply.

## Approaches

### 1. Count papers by citation number (capped at n), scan from the top

**Complexity.** O(n) time and space.

**Choose it when** asked this question.

<!-- code: counting -->

### 2. Sort descending, find the last rank with citations ≥ rank

**Complexity.** O(n log n) time.

**Choose it when** you want the version that mirrors the definition.

<!-- code: sort_scan -->

## The general form

*The largest k such that at least k elements are ≥ k (or satisfy a threshold tied to k):*

- 274 H-Index, 275 H-Index II (sorted input, binary search).
- 1608 Special Array With X Elements Greater Than or Equal X (exactly x).
- 2141-style "largest k for which a greedy check passes": binary search on the answer.
- Counting sort on clamped keys: 41, 164, 347 (bucket by frequency), 1122 Relative Sort Array.

## Edge cases

- All zeros (h = 0).
- Every paper cited more than n times (h = n).
- An h that is not one of the citation counts.
- A single paper.

## Related problems

- 275 H-Index II, 1608 Special Array With X Elements Greater Than or Equal X, 347 Top K Frequent Elements,
  164 Maximum Gap.
