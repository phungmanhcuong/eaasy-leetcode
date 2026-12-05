## The task

Sticks of lengths `1 … n` stand in a row. A stick is visible from the left if no longer stick is in front of it.
Count the arrangements where exactly `k` sticks are visible, modulo 10⁹ + 7.

## Background

**Look at where the shortest stick goes.** Add sticks one at a time, each new one being shorter than all
earlier ones.

- If it goes **at the front**, it is visible (nothing in front of it), and it does not hide anyone: one more
  visible stick.
- If it goes **anywhere else** (behind one of the `m − 1` other sticks), it is hidden, and it hides nobody
  (everything is longer).

```text
ways[m][k] = ways[m − 1][k − 1] + (m − 1) · ways[m − 1][k]
```

(These are the Stirling numbers of the first kind.)

## Approaches

### 1. Think about where the shortest stick goes: at the front it is visible (one fewer to find among the rest), anywhere else (n - 1 places) it is hidden; ways[n][k] = ways[n-1][k-1] + (n-1) * ways[n-1][k]

**Complexity.** O(n · k) time, O(k) space.

<!-- code: dp_shortest_last -->

## The general form

*Count arrangements by a property: decide where the smallest (or largest) item goes.*

- 1866 Number of Ways to Rearrange Sticks With K Sticks Visible.
- 1420 Build Array Where You Can Find The Maximum Exactly K Comparisons.
- 629 K Inverse Pairs Array.

## Edge cases

- `k = n` (only sorted order).
- `k = 1` (the tallest in front: `(n − 1)!`).

## Related problems

- 1420, 629.
