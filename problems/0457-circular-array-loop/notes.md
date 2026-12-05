## The task

In a circular array of non-zero integers, position `i` sends you `nums[i]` steps forward (positive) or backward
(negative), wrapping around. Decide whether there is a **cycle** that has more than one position and in which
all moves go in the **same direction**.

## Background

**A functional graph.** Every index has exactly one outgoing edge, `i → (i + nums[i]) mod n`. In such a graph
every walk eventually runs into a cycle (problem 141's "iterate a function" picture). The question adds two
filters on the cycle: all its elements have the **same sign**, and its **length exceeds 1** (an index that maps
to itself does not count).

**Solving it start by start.** From each index, follow the edges while the direction stays the same:

- if the walk reaches an index of the **other sign**, this path cannot be part of a valid cycle;
- if it reaches an index that maps to **itself**, likewise;
- if it comes back to an index **visited earlier in this same walk**, a valid cycle has been found.

**Making it linear: never walk the same cell twice.** Once a walk has failed, every cell on it is known to lead
nowhere. Two ways to remember that:

- **colouring** with an extra array: mark each visited cell with the id of the walk that visited it. Meeting a
  cell of the *current* walk means a cycle; meeting a cell of an *earlier* walk means a dead end (that walk
  already failed);
- **O(1) memory:** detect the cycle with fast and slow pointers (no marks needed), and after a failed walk
  overwrite its cells with 0, which the step function treats as "dead".

Either way each cell is processed a constant number of times: O(n).

**Modulo with negative numbers.** In Java `%` keeps the sign of the dividend: `(i + nums[i]) % n` can be
negative. Normalise with `((x % n) + n) % n`. Python's `%` is already non-negative.

**The three conditions to check when a cycle is detected** (and where wrong answers come from): same direction
throughout, not a self-loop, and the meeting really is inside the current walk.

## Approaches

### 1. Follow the single outgoing edge from each start, marking nodes with the start that reached them

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question; the simplest correct version.

<!-- code: coloring -->

### 2. Fast and slow pointers from each start, zeroing out dead paths

**Complexity.** O(n) time, O(1) extra space (on a copy here, to keep the input intact).

**Choose it when** the follow-up asks for constant memory.

<!-- code: fast_slow -->

## The general form

See the "iterate a function" table in [problem 141](../0141-linked-list-cycle/README.md). Cycles in graphs
where every node has one outgoing edge:

- 457 Circular Array Loop (with direction and length conditions).
- 287 Find the Duplicate Number, 142 Linked List Cycle II (find the entrance).
- 565 Array Nesting (longest cycle in a permutation).
- 2360 Longest Cycle in a Graph, 2127 (general functional graphs: time stamps per walk).
- 202 Happy Number (the function is "sum of squared digits").

## Edge cases

- Self-loops (`nums[i]` a multiple of `n`).
- A cycle that mixes directions.
- A tail that leads into a valid cycle (the tail's start must report true as well).
- Steps larger than the array length; negative modulo in Java.

## Related problems

- 141 Linked List Cycle, 287 Find the Duplicate Number, 565 Array Nesting, 2360 Longest Cycle in a Graph.
