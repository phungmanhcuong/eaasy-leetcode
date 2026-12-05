## The task

Design a set of integers with `insert(val)`, `remove(val)` (both report whether the set changed) and
`getRandom()`, which returns each current element with **equal probability**. All three must run in O(1)
average time.

## Background

**No single structure does all three.**

| Structure | insert / remove / contains | uniform random element |
|---|---|---|
| hash set | O(1) | no direct access by position: O(n) |
| array | search and delete in the middle: O(n) | O(1): pick a random index |

**Combine them.** Keep the elements in an **array** (for random access) and a **hash map from value to its
index in the array** (for O(1) lookup). Insertion appends to the array and records the index.

**The one trick: delete by swapping with the last.** Removing from the middle of an array shifts everything
behind it. The order of the array does not matter here, so:

```text
move the last element into the hole,   update that element's index in the map,   shrink the array by one
```

All O(1). The special case is deleting the element that *is* the last one: nothing needs to move. Getting the
order of these few statements right (and not re-inserting the removed value into the map) is the whole
difficulty; remove the map entry first, pop the last cell, and then fill the hole only if the hole was not the
last cell.

**Uniform choice.** A random index into the array of current elements gives each element probability `1/n`.
This works because the array has **no holes**: the swap keeps it dense.

**The idea in general.** When one structure cannot offer all required operations, pair two and keep them
consistent: array + index map here, hash map + doubly linked list for an LRU cache (146), heap + hash map for
lazy deletion (480), two heaps for a median (295).

## Approaches

### 1. Array of values + map from value to its index; delete by swapping with the last

**Complexity.** O(1) average for every operation, O(n) memory.

<!-- code: map_and_array -->

## The general form

*O(1) deletion from an unordered array: overwrite with the last element.*

- 380 Insert Delete GetRandom O(1).
- 381 Insert Delete GetRandom O(1) - Duplicates allowed (a set of indices per value).
- 710 Random Pick with Blacklist (remap forbidden indices to the tail).
- 519 Random Flip Matrix (a virtual array with a swap map).
- 27 Remove Element (the swap-with-last variant of in-place removal).
- 146 LRU Cache, 432 All O`one Data Structure (other map + sequence combinations).

## Edge cases

- Removing the element stored in the last cell (also: the only element).
- Inserting a value that is present; removing one that is absent.
- Removing and re-inserting the same value.

## Related problems

- 381 Insert Delete GetRandom O(1) - Duplicates allowed, 710 Random Pick with Blacklist, 146 LRU Cache, 398.
