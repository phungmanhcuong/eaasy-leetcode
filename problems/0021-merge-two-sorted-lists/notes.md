## The task

Two linked lists are sorted in ascending order. Join their nodes into one sorted list and return its head. The
existing nodes are re-linked; no new nodes are needed.

## Background

**Merging** is the basic operation on sorted data: the smallest element not yet taken is always at the front of
one of the two inputs, so one comparison decides the next output element. It takes linear time, it is the "conquer"
half of merge sort, and it is how databases join sorted runs on disk.

Two details recur in every merge:

- **The tail.** When one input is used up, the rest of the other is appended whole. On linked lists this is one
  pointer assignment, on arrays a copy loop.
- **Stability.** Taking from the first list on ties (`<=`) keeps equal elements in their original relative order.
  That property is why merge sort is the standard stable sort.

On linked lists merging needs **no extra memory**, because nodes are re-linked instead of copied. On arrays it
needs a buffer; this difference is the reason merge sort is the natural sort for linked lists (problem 148).

## Approaches

### 1. Loop with a dummy head

Keep a `tail` pointer on the last node of the result, starting at a dummy node. Attach the smaller of the two
front nodes, advance in that list, repeat; finally attach what is left.

**Complexity.** Time O(m + n), extra space O(1).

**Choose it when** asked this question; no depth limit.

<!-- code: iterative -->

### 2. Recursion: smaller head, then merge the rest

The merged list is the smaller head followed by the merge of everything else.

**Complexity.** Time O(m + n); the stack is as deep as the result is long (at most 100 here).

**Choose it when** the lists are short and the recursive definition is what you want to show.

<!-- code: recursive -->

## The general form

*Combine sorted sequences by repeatedly taking the smallest front element:*

- **Two arrays in place (88):** merge from the back, so nothing is overwritten.
- **k lists (23):** a min-heap of the k front nodes, or merge pairs in rounds (divide and conquer): O(N log k).
- **Sort a list (148):** split in the middle, sort both halves, merge.
- **Set operations on sorted data:** intersection (349/350), union, difference: the same two-pointer walk with a
  different action on `<`, `=`, `>`.
- **Count inversions / smaller elements after self (315):** count during the merge step.

## Edge cases

- One or both lists empty.
- All of one list before all of the other.
- Equal values across the lists.

## Related problems

- 23 Merge k Sorted Lists, 88 Merge Sorted Array, 148 Sort List, 2 Add Two Numbers.
