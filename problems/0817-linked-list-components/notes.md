## The task

A linked list holds distinct values, and `nums` is a subset of them. Two values of `nums` are connected if
they are adjacent in the list. Return the number of connected components (maximal runs of consecutive list
nodes whose values are all in `nums`).

## Background

**The list order is what matters, not the order of `nums`.** Mark the chosen values in a hash set (O(1)
membership) and walk the list once. The chosen nodes form **runs**; each run is one component.

**Count runs by one of their ends.** A run has exactly one last node: *a chosen node whose successor is absent
or not chosen*. Counting those nodes counts the runs, with no state carried between iterations. (Equivalently,
count run starts with a boolean "was the previous node chosen".)

```text
list:    0 → 1 → 2 → 3 → 4          nums = {0, 1, 3, 4}
chosen:  ✓   ✓   ·   ✓   ✓
run ends:    ^           ^           → 2 components
```

**"Count the boundaries" is a reusable way to count groups** in a sequence: islands in a 1-D array, words in a
string (434: a word starts where a non-space follows a space), groups of ones (1784), segments of equal
values.

No union-find or graph search is needed: in a path, components are just runs.

## Approaches

### 1. Walk the list; a component ends at a node in the set whose successor is not in the set

**Complexity.** O(n + m) time, O(m) space for the set.

<!-- code: count_run_ends -->

## The general form

*Count maximal runs in a sequence by counting run boundaries:*

- 817 Linked List Components.
- 434 Number of Segments in a String.
- 1784 Check if Binary String Has at Most One Segment of Ones.
- 485 Max Consecutive Ones (longest run instead of the number of runs).
- 200 Number of Islands (the two-dimensional version needs a traversal).

## Edge cases

- All values chosen (one component).
- No two chosen values adjacent (as many components as values).
- A run ending at the tail.
- A single node.

## Related problems

- 434 Number of Segments in a String, 485 Max Consecutive Ones, 128 Longest Consecutive Sequence.
