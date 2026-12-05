## The task

A graph has weighted edges (there can be several between the same two nodes). For each query `(p, q, limit)`,
is there a path from `p` to `q` that uses only edges **shorter than** `limit`?

## Background

**Answer the queries in a smart order.** If the queries are handled from the smallest limit to the largest,
the set of allowed edges only grows. So sort the edges by length and the queries by limit. Before each query,
add every edge that is now allowed, using union-find to track which nodes are connected. Then the answer is
just "are `p` and `q` in the same group?".

Answering queries in a different order than given, then putting the answers back in place, is called solving
them **offline**.

**Related offline + union-find problems:** 1724 (online version), 2421, 1627.

## Approaches

### 1. Sort the queries by their limit and the edges by length; for each query, first join every edge shorter than its limit, then check whether the two nodes are in the same group

**Complexity.** O((E + Q) log(E + Q)) for sorting, nearly linear union-find work.

<!-- code: offline_union -->

## The general form

*Many queries with a threshold on a growing structure: sort the queries, add items as the threshold grows.*

- 1697 Checking Existence of Edge Length Limited Paths.
- 1707 Maximum XOR With an Element From Array.
- 2421 Number of Good Paths.

## Edge cases

- An edge exactly as long as the limit (not allowed).
- No edges at all.

## Related problems

- 1707, 2421.
