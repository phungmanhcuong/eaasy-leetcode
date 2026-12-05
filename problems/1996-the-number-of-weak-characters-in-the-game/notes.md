## The task

A character is *weak* if some other character has both a strictly higher attack and a strictly higher defense.
Count the weak characters.

## Background

**Sort by attack, highest first.** Then everyone seen before has a higher (or equal) attack. A character is weak if
one of them also had a higher defense: keep the highest defense seen so far.

**The tie trick.** Characters with the **same** attack must not count against each other. Sorting equal attacks by
defense from **low to high** guarantees that, within a tie, nobody with a higher defense comes earlier.

## Approaches

### 1. Sort by attack from high to low, and by defense from low to high for equal attack; scanning, a character is weak if some earlier one had a higher defense

**Complexity.** O(n log n).

<!-- code: sort_attack_desc -->

## The general form

*"Beaten in both keys": sort by one key, scan the other, handle ties with the sort order.*

- 1996 The Number of Weak Characters in the Game.
- 354 Russian Doll Envelopes.

## Edge cases

- Equal attack values.

## Related problems

- 354.
