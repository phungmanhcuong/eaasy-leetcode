## The task

Among `n` people, the *town judge* trusts nobody and is trusted by everybody else. Given the pairs
`[a, b]` ("a trusts b"), return the judge's label or −1.

## Background

**Degrees of a directed graph.** The judge is the node with **in-degree `n − 1`** and **out-degree 0**.

**One array suffices.** Let `score = in-degree − out-degree`. Since in-degree ≤ `n − 1` and out-degree ≥ 0,

```text
score == n − 1   ⇔   in-degree == n − 1 and out-degree == 0
```

(Pairs are distinct, so in-degrees count distinct people.) At most one person can qualify: if two did, each
would have to trust the other.

**Edge case.** `n = 1` with no pairs: person 1 is the judge (trusted by all zero others): the formula gives
score 0 = n − 1.

**Related: the celebrity problem (277).** There the relation is hidden behind a `knows(a, b)` query and the
goal is O(n) queries: eliminate one candidate per query (if `a` knows `b`, `a` is out; otherwise `b` is out),
then verify the survivor. With the edges given explicitly, counting degrees is simpler.

## Approaches

### 1. Score = (people who trust you) - (people you trust); the judge is the only one with score n - 1

**Complexity.** O(n + e) time, O(n) space.

<!-- code: degree_score -->

## The general form

*Identify a special node by its degrees:*

- 997 Find the Town Judge (in n − 1, out 0).
- 277 Find the Celebrity (the same with queries).
- 1791 Find Center of Star Graph.
- 1557 Minimum Number of Vertices to Reach All Nodes (in-degree 0).
- 207 Course Schedule (in-degrees drive the topological sort).

## Edge cases

- `n = 1` (the single person is the judge).
- A candidate trusted by all who also trusts someone.
- Nobody trusted by everyone.

## Related problems

- 277 Find the Celebrity, 1791, 1557.
