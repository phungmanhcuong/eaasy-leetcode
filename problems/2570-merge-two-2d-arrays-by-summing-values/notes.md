## The task

Two lists of `[id, value]` are sorted by id (ids unique inside each list). Merge them into one list sorted by id, adding the
values of ids that appear in both.

## Background

**Merge like merge sort.** Walk both lists; take the smaller id, or add the two values when the ids match.

## Approaches

### 1. Both lists are sorted by id: walk them together, adding the values when the ids match and copying otherwise

**Complexity.** O(n + m).

<!-- code: merge_by_id -->

## The general form

See [problem 88](../0088-merge-sorted-array/README.md): merge two sorted lists with two pointers.

- 2570 Merge Two 2D Arrays by Summing Values.
- 88 Merge Sorted Array.

## Edge cases

- An id in only one list.

## Related problems

- 88.
