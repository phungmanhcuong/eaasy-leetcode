## The task

Walk from the top-left to the bottom-right cell of a height map, moving up, down, left or right. A path's
*effort* is its **largest** height difference between two neighbouring cells. Return the smallest possible
effort.

## Background

**Like a shortest path, but the cost is a maximum instead of a sum.** Extending a path can never lower its
largest step. That is the property Dijkstra's algorithm needs, so it still works: always continue from the
cell with the smallest effort found so far; the first time the corner is taken from the heap, its effort is
final.

**Other ways that also work:**

- **Binary search on the effort** `E`: can the corner be reached using only steps `≤ E`? (A BFS answers it.)
- **Union-find**: add the links between neighbours from smallest step to largest, until the start and the
  corner are joined; the last step added is the answer.

**Related:** 778 (swim in rising water), 1514, 1102.

## Approaches

### 1. Dijkstra's algorithm where a path's cost is its largest height step instead of a sum; the first time the corner comes off the heap, its effort is the answer

**Complexity.** O(m · n · log(m · n)) time, O(m · n) space.

<!-- code: dijkstra_max_step -->

## The general form

See [problem 1514](../1514-path-with-maximum-probability/README.md): Dijkstra works for any path cost that
never gets better as the path grows.

- 1631 Path With Minimum Effort.
- 778 Swim in Rising Water.
- 1102 Path With Maximum Minimum Value.

## Edge cases

- A single cell (0).
- A detour with gentler steps beats the direct way.

## Related problems

- 778, 1102.
