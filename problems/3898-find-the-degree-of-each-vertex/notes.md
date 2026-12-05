## The task

Given an adjacency matrix, return every vertex's degree.

## Background

**Row sums.** Row `i` has a 1 for each edge touching vertex `i`.

## Approaches

### 1. A vertex's degree is the number of 1s in its row

**Complexity.** O(n²).

<!-- code: row_sums -->

## The general form

*Adjacency matrix questions: rows and columns answer degree questions directly.*

- 3898 Find the Degree of Each Vertex.
- 1615 Maximal Network Rank.

## Edge cases

- One vertex (degree 0).

## Related problems

- 1615.
