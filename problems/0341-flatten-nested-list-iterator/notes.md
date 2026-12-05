## The task

A nested list holds integers and lists, which may hold further lists, to any depth. Implement an iterator with
`next()` and `hasNext()` that returns the integers in order, as if the structure were flattened.

## Background

The nested list is a **tree** (lists are inner nodes, integers are leaves) and the required order is its
depth-first, left-to-right traversal. A recursive DFS produces everything at once; an iterator must be able to
**stop after each element and resume later**. Two designs:

**Eager: flatten in the constructor.** Run the recursive DFS once, store all integers in an array, and iterate
over the array. Trivial and correct; but it does all the work and uses O(n) memory up front, even if the caller
only wants the first element, and it cannot handle a structure that is very large or produced on demand.

**Lazy: an explicit stack is a paused recursion.** Keep a stack with one entry per list that is currently
"open": the list and the position reached in it (in Java, simply that list's own iterator). To find the next
integer:

```text
while the stack is not empty:
    look at the top list
    if it is exhausted:            pop it
    else if its next item is an integer:   that is the answer
    else (a list):                 step over it in the parent and push it
```

Memory is O(depth), and work is done only when elements are requested. This is the general recipe for turning a
recursive traversal into an iterator (problem 173 does it for a binary search tree).

**The crucial rule: do the searching in `hasNext()`.** Empty lists can hide anywhere (`[[], [[]]]` contains no
integer at all), so "is there another integer?" cannot be answered without looking ahead. `hasNext()` must
advance the stack until an integer is actually on top, and it must be **idempotent**: calling it twice must not
skip anything. `next()` calls `hasNext()` first and then consumes the integer found.

## Approaches

### 1. A stack of positions inside the nested lists; work is done in hasNext

**Complexity.** Every item is pushed and visited once: O(1) amortised per element, O(depth) memory.

**Choose it when** asked this question: it is what "iterator" means.

<!-- code: stack_lazy -->

### 2. Flatten everything in the constructor

**Complexity.** O(n) time and memory in the constructor; O(1) per call.

**Choose it when** a first version is needed quickly; then state its cost.

<!-- code: flatten_eagerly -->

## The general form

See the iterator list in [problem 284](../0284-peeking-iterator/README.md). *A recursion turned into a
resumable iterator with an explicit stack:*

- 341 Flatten Nested List Iterator.
- 173 Binary Search Tree Iterator (stack of left spines).
- 251 Flatten 2D Vector (two indices: the degenerate case with depth 2).
- 339 / 364 Nested List Weight Sum (the same structure, plain recursion with a depth).
- 385 Mini Parser (builds the structure this iterator reads).

## Edge cases

- Empty lists, alone and nested (no integer at all).
- An empty list between two integers.
- A single integer nested many levels deep.
- `hasNext()` called repeatedly without `next()`.

## Related problems

- 173 Binary Search Tree Iterator, 251 Flatten 2D Vector, 385 Mini Parser, 339 Nested List Weight Sum.
