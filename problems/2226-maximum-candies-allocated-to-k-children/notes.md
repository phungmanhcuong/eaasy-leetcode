## The task

Piles of candies may be split into smaller piles, but not merged. Give `k` children one pile each, all the same size.
Return the largest possible size (0 if impossible).

## Background

**Binary search the size `x`.** A pile of `c` candies can serve `c / x` children (rounded down). If the piles together
serve at least `k` children, size `x` works, and so does any smaller size. `k` can be up to 10¹², so the count needs 64
bits.

## Approaches

### 1. Binary search the pile size x; a pile of c candies gives c / x children their share; x works when that adds up to at least k

**Complexity.** O(n log max).

<!-- code: search_pile_size -->

## The general form

See [problem 875](../0875-koko-eating-bananas/README.md): binary search the answer with a counting check.

- 2226 Maximum Candies Allocated to K Children.
- 1011 Capacity To Ship Packages Within D Days.

## Edge cases

- Not enough candies for even 1 each (0).

## Related problems

- 875, 1011.
