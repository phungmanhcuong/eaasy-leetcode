## The task

An `m × n` binary matrix starts with all zeros. `flip()` picks a cell that is still 0 **uniformly at random**,
sets it to 1 and returns its position; `reset()` sets everything back to 0. The matrix can have up to 10⁸
cells, while `flip` is called at most 1000 times; the number of calls to the random function should be small.

## Background

**Sampling without replacement** from `m·n` items, one at a time, where the items are far too many to store.

**Flatten first.** Cell `(r, c)` is the integer `r·n + c` (problem 566): the task is to draw distinct integers
from `0 … m·n − 1`.

**Fisher-Yates, one step per flip.** The shuffle of problem 384 builds a random permutation by repeatedly
picking a random element among the not-yet-chosen ones and swapping it out of the way:

```text
i = random index in [0, remaining)
answer = a[i]
a[i] = a[remaining − 1]        (the last unused element fills the hole)
remaining −= 1
```

Each flip is exactly one such step: one random number, O(1) work, and every remaining cell is equally likely.

**The array is virtual.** Initially `a[i] = i`, and after `k` flips at most `k` positions differ from that.
Store only the **exceptions** in a hash map: `a[i]` is `map.get(i)` if present, else `i`. Memory is proportional
to the number of flips (≤ 1000), not to the 10⁸ cells. `reset` clears the map.

A hash map standing in for a huge, mostly-default array is a general device (sparse arrays, lazy
initialisation; problem 710 remaps a blacklist the same way).

**The simple alternative: rejection.** Draw a random cell and retry if it was flipped before (a hash set of
flipped cells). With at most 1000 flips in 10⁸ cells collisions are rare; but when the matrix is small or
nearly full, the expected number of random calls per flip grows without bound (the coupon-collector effect),
which is what the problem's follow-up warns about.

## Approaches

### 1. Partial Fisher-Yates over the cell indices, with a hash map standing in for the array

**Complexity.** O(1) time and exactly one random number per flip; O(flips) memory.

**Choose it when** asked this question.

<!-- code: virtual_swap_map -->

### 2. Draw random cells until one is found that has not been flipped

**Complexity.** O(1) expected while few cells are flipped; total·ln(total) random calls to flip everything.

**Choose it when** the matrix is huge compared with the number of flips; state the weakness.

<!-- code: rejection_with_set -->

## The general form

See [problem 384](../0384-shuffle-an-array/README.md) (Fisher-Yates) and
[problem 380](../0380-insert-delete-getrandom-o1/README.md) (swap with the last to delete in O(1)).

- 519 Random Flip Matrix (draw without replacement from a huge range).
- 710 Random Pick with Blacklist (a range with forbidden values, remapped once).
- 380 / 381 (the same swap-with-last on a real array).
- 398, 382 (reservoir sampling: one item from a stream).

## Edge cases

- A 1 × 1 matrix.
- Flipping every cell (the last flips must still be found in O(1)).
- `reset` followed by new flips.
- Uniformity of the second and later flips, not only of the first.

## Related problems

- 384 Shuffle an Array, 710 Random Pick with Blacklist, 380 Insert Delete GetRandom O(1), 566.
