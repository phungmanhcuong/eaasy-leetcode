## The task

Children stand in a line, each with a rating. Give out candies so that every child gets at least one and any
child with a **higher rating than a neighbour** gets more candies than that neighbour. Return the minimum total.

## Background

**Two independent one-sided constraints.** The rule mentions both neighbours, which makes it look circular: the
candies of child `i` depend on `i − 1` and `i + 1`, which depend on theirs. Split the rule:

- **left rule:** if `ratings[i] > ratings[i−1]` then `candies[i] > candies[i−1]`;
- **right rule:** if `ratings[i] > ratings[i+1]` then `candies[i] > candies[i+1]`.

Each rule alone is easy: one sweep in its own direction gives the smallest values that satisfy it
(`left[i] = left[i−1] + 1` on a rise, else 1). A distribution satisfies both rules exactly when it is at least
`left[i]` and at least `right[i]` everywhere, so the smallest one is

```text
candies[i] = max(left[i], right[i])
```

**Why the maximum is feasible and minimal.** Minimal: any valid distribution must be ≥ `left` and ≥ `right`
pointwise, since each is the least solution of a subset of the constraints. Feasible: if `ratings[i] >
ratings[i−1]`, then `left[i] > left[i−1]`, and `right[i] ≥ 1`… one checks that taking the maximum on both sides
keeps each strict inequality (the side that is larger at `i − 1` is also larger at `i` or the left rule already
dominates). The second pass in the code enforces it directly: it only ever *raises* a value, and only when the
right rule demands it, so the left rule stays satisfied.

"Solve each direction's constraint with its own sweep, combine with max (or min)" is the pattern of problem 42
(water = min of two maxima) and 238.

**Equal ratings carry no constraint.** `[1, 2, 2]` → `1, 2, 1`: the second 2 may get fewer candies than the
first. Using `>=` in the comparisons is the standard bug.

**Constant memory.** The line is a sequence of rising runs, falling runs and plateaus. A rising run of length
`u` costs `2, 3, …, u + 1`; a falling run of length `d` costs `d, d − 1, …, 1` read forwards; the peak between
them must exceed both sides, so it gets `max(u, d) + 1`. Counting run lengths during one pass gives the total
without storing anything.

## Approaches

### 1. Left-to-right pass, right-to-left pass, take the maximum

**Complexity.** Time O(n), space O(n).

**Choose it when** asked this question; the proof is short and the code hard to get wrong.

<!-- code: two_passes -->

### 2. One pass counting rising and falling slopes

On a fall of current length `down`, add `down` candies (every child of the falling run moves up by one, in
effect); when the fall has become longer than the rise before it, the peak must be raised too: one extra.

**Complexity.** Time O(n), space O(1).

**Choose it when** the follow-up asks for constant memory.

<!-- code: one_pass_slopes -->

## The general form

*Minimum values under "greater than a neighbour" constraints:* longest path in the DAG of constraints. On a line
that is two sweeps; in general, process elements in increasing order of rating (or topologically).

- 135 Candy: a line.
- 1632 Rank Transform of a Matrix, 2392 Build a Matrix With Conditions: rows and columns, with equal values
  grouped by union-find.
- 329 Longest Increasing Path in a Matrix: the same "longest chain of strict increases", by DFS with memo.
- 42 Trapping Rain Water, 238 Product of Array Except Self: the two-sweep combination pattern.

## Edge cases

- Equal neighbours (no constraint between them).
- A fall longer than the rise before it (the peak must be raised).
- Strictly rising or falling lines: `1 + 2 + … + n`.
- A single child.

## Related problems

- 42 Trapping Rain Water, 238 Product of Array Except Self, 329 Longest Increasing Path in a Matrix,
  1632 Rank Transform of a Matrix.
