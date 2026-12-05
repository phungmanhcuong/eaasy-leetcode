## The task

Each person is a pair `[h, k]`: height `h`, and `k` = the number of people **in front** of this person whose
height is **greater than or equal to** `h`. The people are given in random order; reconstruct the queue.

## Background

**Find an order of processing in which each decision is final.** A person's `k` only counts people who are at
least as tall. Shorter people are **invisible** to taller ones. That asymmetry suggests placing people in order
of height, so that when someone is placed, everything relevant to them is already known (or nothing placed
later can disturb them).

**Tallest first, insert at index `k`.** Sort by height descending. When a person `[h, k]` is handled, everyone
already in the queue is at least as tall, so exactly `k` of them must stand in front: **insert at position
`k`**. People inserted later are shorter (or equal with a larger `k`), and inserting a shorter person anywhere
never changes the count of a taller one. Each insertion is therefore final.

*Ties:* among equal heights, process the smaller `k` first: the one with `k = 0` must already be in the queue
when the one with `k = 1` (who must have an equally tall person in front) is inserted.

**Shortest first, the k-th empty slot.** The mirror image: take people in increasing height into an array of `n`
empty slots. Everyone not yet placed is at least as tall, and all of them will end up in the currently empty
slots; so the person must leave exactly `k` **empty** slots in front: take the `(k+1)`-th empty slot. *Ties:*
among equal heights, process the larger `k` first, so that the equal-height people who must be in front find
empty slots there.

Both are O(n²) (list insertion, or scanning for the slot). The "k-th empty slot" query can be answered in
O(log n) with a Fenwick tree or a segment tree of free counts, giving O(n log n) overall.

**The idea to keep:** when constraints only look in one direction (here: at taller people), **sort so that the
constraining elements come first** and then place each element greedily.

## Approaches

### 1. Tallest first; insert each person at index k

**Complexity.** O(n log n) to sort plus O(n²) for the insertions.

**Choose it when** asked this question: the shortest solution.

<!-- code: tallest_first_insert -->

### 2. Shortest first; put each person in the k-th still empty slot

**Complexity.** O(n²) as written; O(n log n) with a tree that finds the k-th empty slot.

**Choose it when** the follow-up asks for O(n log n), as the starting point for the tree version.

<!-- code: shortest_first_slots -->

## The general form

*Reconstruct an arrangement from "how many larger / smaller elements are in front" counts:*

- 406 Queue Reconstruction by Height.
- 315 Count of Smaller Numbers After Self (the forward direction: compute such counts).
- 2343-style "k-th free position" queries; 1505 Minimum Possible Integer After at Most K Adjacent Swaps (Fenwick
  tree of remaining positions).
- 354 Russian Doll Envelopes, 1996 (the same device: a sort order with a deliberate tie-break).
- Lehmer code / inversion tables: a permutation is determined by these counts.

## Edge cases

- Equal heights (they count for each other; the tie-break in the sort matters).
- One person.
- Everyone with `k = 0` (sorted by height ascending).

## Related problems

- 315 Count of Smaller Numbers After Self, 354 Russian Doll Envelopes, 1996 The Number of Weak Characters in the
  Game, 2512.
