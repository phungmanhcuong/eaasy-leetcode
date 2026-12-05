## The task

`k` times, choose a pile and remove `floor(pile / 2)` stones from it. Minimise the stones left.

## Background

**Always halve the biggest pile.** It loses the most stones. A max-heap keeps the biggest pile on top.

## Approaches

### 1. Each time, take the largest pile from a max-heap and remove floor(pile / 2) stones

**Complexity.** O(n + k log n).

<!-- code: halve_largest -->

## The general form

*Repeatedly act on the largest item: a max-heap.*

- 1962 Remove Stones to Minimize the Total.
- 1046 Last Stone Weight.

## Edge cases

- Piles of 1 (nothing to remove).

## Related problems

- 1046.
