## The task

An infinite row of stacks, each of capacity `capacity`:

- `push(val)` puts `val` on the **leftmost** stack that is not full;
- `pop()` removes and returns the top of the **rightmost non-empty** stack (−1 if all are empty);
- `popAtStack(index)` pops from the given stack (−1 if it is empty).

## Background

**Two extreme positions must be found quickly.**

- *Leftmost stack with room* (for `push`): a **min-heap of candidate indices**. Whenever a pop makes room
  in stack `i`, push `i`.
- *Rightmost non-empty stack* (for `pop`): keep the stacks in a growable list and **trim empty stacks from
  its end**; then the last stack is the answer.

**Lazy cleanup.** The heap may contain entries that are no longer valid:

- duplicates, or indices of stacks that have been filled again;
- indices beyond the end of the list, after trimming.

Rather than deleting them eagerly, discard invalid entries when they come to the top during a `push`. Each
entry is pushed once and discarded once: amortised O(log n).

**Why an index beyond the end is safe to drop.** If stacks were trimmed and later recreated by pushes, they
were created through the heap again (a new entry for `len(stacks)`), so no valid position is lost.

**Alternative structure.** An ordered set (`TreeSet`) of indices with room gives O(log n) deletion without
laziness; a second ordered set of non-empty stacks removes the trimming loop.

**The pattern "heap + lazy deletion"** recurs wherever the heap's keys go stale: 480 (sliding-window
median), 2034 (stock price), 1845 (seat reservation), 855 (exam room), Dijkstra with outdated distances.

## Approaches

### 1. A list of stacks plus a min-heap of indices that have room; stale heap entries and empty trailing stacks are cleaned up lazily

**Complexity.** Amortised O(log n) per operation, O(n) space.

<!-- code: heap_of_open_stacks -->

## The general form

*Smallest available slot under insertions and removals: min-heap (or ordered set) of free slots.*

- 1172 Dinner Plate Stacks.
- 1845 Seat Reservation Manager, 379 Design Phone Directory.
- 2336 Smallest Number in Infinite Set.
- 895 Maximum Frequency Stack (stacks indexed by frequency).
- 716 Max Stack.

## Edge cases

- `pop` or `popAtStack` on empty structures (−1).
- A hole in the middle that the next `push` must fill.
- Empty stacks at the right end (skipped by `pop`).
- `popAtStack` with an index that does not exist.

## Related problems

- 1845, 2336, 895, 155 Min Stack.
