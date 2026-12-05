## The task

Pick exactly `k` numbers and process them in any order. Each one is added either as it is or times the current `mul`; `mul` drops by 1 after every
number. Return the largest total.

## Background

**Each number's factor.** The `t`-th processed number (counting from 0) can earn `x · max(1, mul − t)`: multiply when `mul − t` is above 1, otherwise
just add it.

**Who gets which factor.** The factors only go down. Larger numbers should get larger factors (swapping a mismatched pair never lowers the total), and
the `k` largest numbers are the best ones to pick. So sort, and give the largest number the first factor, the next the second, and so on.

## Approaches

### 1. Take the k largest numbers; the t-th processed number gets the factor max(1, mul - t + 1), and the largest numbers should get the largest factors, so pair them in sorted order

**Complexity.** O(n log n).

<!-- code: biggest_get_biggest_multiplier -->

## The general form

*Assign falling weights to chosen items: biggest item with biggest weight (rearrangement inequality).*

- 3974 Maximum Total Sum of K Selected Elements.
- 1874 Minimize Product Sum of Two Arrays (paid; not in this repo).

## Edge cases

- `mul` drops to 1 or below (just add).

## Related problems

- 2706.
