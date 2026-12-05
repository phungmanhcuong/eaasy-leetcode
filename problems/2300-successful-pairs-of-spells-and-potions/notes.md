## The task

A spell and a potion form a successful pair if their product is at least `success`. For each spell, count the potions
that make a successful pair with it.

## Background

**Sort the potions.** For a spell `s`, the potions that work are exactly those of at least `⌈success / s⌉`. In sorted
order they form a suffix, and binary search finds where it starts. Dividing (rounded up) avoids multiplying big numbers.

## Approaches

### 1. Sort the potions; for each spell, the strong enough potions are those at least ceil(success / spell): binary search where they start

**Complexity.** O((n + m) log m).

<!-- code: sorted_potions -->

## The general form

*"How many items pass a threshold?": sort once, binary search for each query.*

- 2300 Successful Pairs of Spells and Potions.
- 2251 Number of Flowers in Full Bloom.

## Edge cases

- `success` larger than any product (0).

## Related problems

- 2251.
