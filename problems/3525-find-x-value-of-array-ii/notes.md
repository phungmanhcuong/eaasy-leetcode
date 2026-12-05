## The task

Each query `[index, value, start, x]` first sets `nums[index] = value` (the change stays). Then, using only `nums[start ..]`, count the prefixes
whose product leaves remainder `x` when divided by `k`.

## Background

**A segment tree that knows its prefixes.** Each node stores:

- the product of its range mod `k`;
- for each remainder, how many prefixes of its range have that product mod `k`.

**Combining two nodes.** Prefixes of the left part stay as they are. A prefix that goes into the right part is the whole left part times a prefix
of the right part, so the right part's counts move from remainder `x` to `(left product · x) mod k`.

**Queries.** Update one leaf and its parents, then combine the nodes covering `start .. n − 1` from left to right. `k` is at most 5, so every step
is cheap.

## Approaches

### 1. A segment tree where each node keeps the product of its range mod k and, for each remainder, how many prefixes of its range have that product; two nodes combine by moving the right node's counts by the left node's product; a query reads the range from start to the end

**Complexity.** O((n + q) · k · log n).

<!-- code: prefix_counts_tree -->

## The general form

*Range queries about prefixes, with updates: a segment tree whose nodes store a small summary that can be combined left to right.*

- 3525 Find X Value of Array II.
- 3524 Find X Value of Array I.

## Edge cases

- An update to an index before `start` (it changes nothing in the answer).

## Related problems

- 3524.
