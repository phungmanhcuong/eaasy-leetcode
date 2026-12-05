## The task

Problem 380 with **duplicates allowed**: a multiset with `insert(val)` (returns true if `val` was not present),
`remove(val)` (removes one copy, returns whether one existed) and `getRandom()`, where the probability of a
value is **proportional to its number of copies**. All O(1) on average.

## Background

Read [problem 380](../0380-insert-delete-getrandom-o1/README.md) first: array for random access, map for
lookup, delete by overwriting with the last element.

**What changes with duplicates.**

- The array stores **every copy** in its own cell. A uniformly random cell then yields each value with
  probability `copies / total`: the weighting needs no extra work.
- A value no longer has one index but several: the map goes from value to a **set of indices**. A set, because
  removal must delete a *specific* index from it in O(1) (when a copy is moved from the last cell into a hole,
  its old index `last` leaves the set and the hole's index enters it).

**Removal, step by step.**

```text
hole = any index from indices[val];  remove it from that set
last = values[lastIndex]
values[hole] = last
indices[last].add(hole);  indices[last].remove(lastIndex)
drop the last cell
if indices[val] is empty: delete the key
```

**The order of the set operations matters** when `val == last` (the removed value is also the one in the last
cell). Doing *add hole, then remove lastIndex* is correct in every case:

- `hole == lastIndex`: the index is added back and removed again: net effect, removed;
- `hole != lastIndex`, same value: the hole stays in the set (its cell still holds the value) and `lastIndex`
  leaves.

Removing `lastIndex` before adding `hole`, or special-casing by comparing values instead of indices, is where
implementations break.

**Empty sets must go.** `insert` reports "was not present" by looking at the map; a leftover empty set would
make a value look present.

## Approaches

### 1. Array of values + map from value to the set of its indices

**Complexity.** O(1) average for every operation, O(n) memory.

<!-- code: map_of_index_sets -->

## The general form

See [problem 380](../0380-insert-delete-getrandom-o1/README.md). Weighted random choice in general:

- 381 (weights = multiplicities: one cell per copy).
- 528 Random Pick with Weight (arbitrary weights: prefix sums + binary search).
- 497 Random Point in Non-overlapping Rectangles (weights = areas).
- 398 Random Pick Index, 382 Linked List Random Node (uniform over an unknown number of candidates: reservoir
  sampling).

## Edge cases

- Removing a value whose copy sits in the last cell (with or without other copies).
- Removing the last remaining element.
- Removing a value that is absent, or more often than it was inserted.
- Re-inserting a value after all its copies were removed (`insert` must report true again).

## Related problems

- 380 Insert Delete GetRandom O(1), 528 Random Pick with Weight, 710 Random Pick with Blacklist, 398.
