## The task

Rearrange the barcodes so that **no two adjacent ones are equal** (a solution is guaranteed). Return any
valid arrangement.

## Background

**When is it possible?** Exactly when the most frequent value occurs at most `⌈n / 2⌉` times: its copies
need pairwise non-adjacent positions, and there are `⌈n / 2⌉` of those (the even indices).

**Construction 1: fill the even indices, then the odd ones.** List the values grouped by value, the **most
frequent first**, and write them into the slots `0, 2, 4, …, 1, 3, 5, …`.

Why no two equal values end up adjacent:

- copies of one value occupy consecutive slots of that sequence, i.e. indices 2 apart, except where the
  sequence wraps from the even to the odd indices;
- a value straddling the wrap occupies some last even indices and some first odd indices. For two of them
  to be adjacent it would need more than `n / 2` copies; only the most frequent value can have that many,
  and it is placed first, starting at index 0, never straddling.

**Construction 2: greedy with a max-heap.** At every position place the remaining value with the highest
count that differs from the previous one (hold the previous value out of the heap for one step). This is
the method of 767 (reorganise string) and generalises to "at least k apart" (358, 621).

**Checking.** The tests verify that the output is a rearrangement of the input with no equal neighbours.

## Approaches

### 1. Order the values by decreasing frequency and write them into the indices 0, 2, 4, ... and then 1, 3, 5, ...

**Complexity.** O(n log n) time (sorting the distinct values), O(n) space.

**Choose it when** asked this question.

<!-- code: fill_alternate_slots -->

### 2. Max-heap of counts: always place the most frequent code that differs from the previous one

**Complexity.** O(n log k) for `k` distinct values.

**Choose it when** the distance constraint may be generalised.

<!-- code: max_heap_two_at_a_time -->

## The general form

See [problem 984](../0984-string-without-aaa-or-bbb/README.md): arrange items with a limit on equal
neighbours.

- 1054 Distant Barcodes, 767 Reorganize String (no equal neighbours).
- 358 Rearrange String k Distance Apart, 621 Task Scheduler.
- 1405 Longest Happy String, 984 String Without AAA or BBB.
- 324 Wiggle Sort II (interleaving halves).

## Edge cases

- A value with exactly `⌈n / 2⌉` copies (it must take all even indices).
- All values different.
- A single barcode.

## Related problems

- 767 Reorganize String, 621 Task Scheduler, 358.
