## The task

Rearrange the letters of a string so that no two adjacent letters are equal. Return any such arrangement, or
`""` if none exists.

## Background

**When is it possible?** A letter with `c` copies needs `c` pairwise non-adjacent positions; a string of
length `n` has at most `⌈n/2⌉` of them (positions 0, 2, 4, …). So

```text
possible  ⇔  (largest count) ≤ ⌈n / 2⌉ = (n + 1) / 2
```

Necessity is clear; the construction below shows sufficiency.

**Construction 1: fill even positions, then odd positions.** Write the letters in order of decreasing count
(all copies of one letter together) into positions `0, 2, 4, …` and, when those run out, `1, 3, 5, …`.

- The most frequent letter goes first and fits entirely into the even positions (by the condition).
- Any other letter either lies entirely in even or entirely in odd positions (non-adjacent), or wraps from the
  last even positions to the first odd positions: its copies at the far right (even) and the far left (odd)
  are not neighbours unless it occupied more than half the string, which only the first letter could.

O(n) plus sorting 26 counts.

**Construction 2: greedy with a max-heap.** Always place the letter with the **most copies remaining** that is
different from the previous one. Implementation trick: after using a letter, **hold it out of the heap for one
round** and re-insert it afterwards; the heap then never offers the letter just placed. If the heap empties
while a letter with copies left is being held, the task was impossible.

*Why "most frequent first":* the danger is being left with several copies of one letter and nothing to
separate them; consuming the largest pile as fast as allowed keeps the piles balanced.

**Generalisation.** "Equal letters at least `k` apart" (358 Rearrange String k Distance Apart, 621 Task
Scheduler) uses the same heap with a waiting queue of length `k` instead of one held letter.

## Approaches

### 1. Place the letters by decreasing count into positions 0, 2, 4, ... and then 1, 3, 5, ...

**Complexity.** O(n) time besides sorting the alphabet.

**Choose it when** asked this question.

<!-- code: fill_even_then_odd -->

### 2. Repeatedly take the most frequent letter that differs from the last one placed

**Complexity.** O(n log A) for an alphabet of size A.

**Choose it when** the cooldown may be longer than one position.

<!-- code: max_heap_alternate -->

## The general form

*Arrange items so that equal ones are separated: handle the most frequent first.*

- 767 Reorganize String (distance 1).
- 621 Task Scheduler (idle slots allowed; count them by formula).
- 358 Rearrange String k Distance Apart (distance k: heap + waiting queue).
- 1054 Distant Barcodes (the same even/odd filling).
- 984 String Without AAA or BBB, 1405 Longest Happy String (at most two equal in a row).

## Edge cases

- The largest count exactly `⌈n/2⌉` (possible, and that letter must take every even position).
- One more than that (impossible).
- A single letter; all letters different.

## Related problems

- 621 Task Scheduler, 1054 Distant Barcodes, 358 Rearrange String k Distance Apart, 1405.
