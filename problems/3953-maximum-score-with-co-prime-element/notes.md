## The task

You may change any element to any value from 1 to `maxVal`, at a cost of 1 each. Then pick one element whose value shares no factor with any other
element. The score is (its value) − (number of changes). Return the best score.

## Background

**Clashing elements get changed to 1.** Once the picked value `v` is fixed, every other element sharing a factor with `v` must change. Changing it to 1
always works (1 shares no factor with anything) and costs 1.

**Two kinds of choices.**

- Keep an element `x` as the pick: the cost is the number of *other* elements sharing a factor with `x`.
- Change one element to `v` (cost 1): if some element clashes with `v`, change that one, which saves fixing it separately.

**Counting clashes for every `v` at once.** The number of elements with no common factor with `v` is `Σ μ(d) · (elements divisible by d)` over the
divisors `d` of `v`, where `μ` is the Möbius function. Adding each `d`'s term to all of its multiples, like a sieve, fills this in for every `v`.

## Approaches

### 1. Every element that shares a factor with the chosen value must be changed (to 1, the cheapest safe value); count, for every value v, how many elements share a factor with it using the Mobius function; then try keeping each element as it is, or changing one element to each v up to maxVal

**Complexity.** O(V log V), with `V = max(maxVal, max(nums))`.

<!-- code: count_non_coprime -->

## The general form

*"How many elements are coprime with v" for every v: Möbius sums over divisors, filled in with a sieve.*

- 3953 Maximum Score with Co-Prime Element.
- 2183 Count Array Pairs Divisible by K.

## Edge cases

- One element (nothing to clash with).
- `maxVal = 1` (changing only helps by making 1s).

## Related problems

- 1979.
