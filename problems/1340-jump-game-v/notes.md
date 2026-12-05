## The task

From index `i` you may jump left or right by up to `d` steps, but only to a **lower** bar, and only if every
bar in between is also lower than `arr[i]`. Starting anywhere, return the most indices you can visit.

## Background

**Jumps always go down.** Every jump lands on a strictly lower bar, so you can never come back: the jumps
form a graph with no cycles. That makes the "longest path" easy:

```text
best(i) = 1 + max best(j) over all j you can jump to from i
```

**Two ways to fill this in.**

- **Memoised recursion** from each index.
- **Process the bars from lowest to highest.** When you handle bar `i`, all lower bars already have their
  answers.

**The "blocked" rule.** Walk outward from `i` in each direction; stop at the first bar that is not lower
(you cannot jump over it or onto it).

**Related "longest path when moves always go downhill" problems:** 329 (longest increasing path in a
matrix), 1048, 2328.

## Approaches

### 1. best(i) = 1 + max best(j) over the indices reachable from i; jumps only go to lower bars, so there are no cycles

**Complexity.** O(n · d) time (plus O(n log n) to sort in the Python version), O(n) space.

<!-- code: memo_dfs -->

## The general form

*Longest path when every move goes "down": memoised search, or process in sorted order.*

- 1340 Jump Game V.
- 329 Longest Increasing Path in a Matrix.
- 2328 Number of Increasing Paths in a Grid.

## Edge cases

- All bars equal (1).
- A tall bar that blocks a direction.
- One bar.

## Related problems

- 329, 2328.
