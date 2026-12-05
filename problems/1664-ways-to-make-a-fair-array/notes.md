## The task

Remove exactly one element. The array is *fair* if the sum at even indexes equals the sum at odd indexes.
Count the indexes whose removal makes the array fair.

## Background

**What happens when index `i` is removed?** Elements before `i` keep their indexes. Elements after `i` move
one place to the left, so an even index becomes odd and an odd one becomes even.

So after removing `i`:

```text
even total = (even sum before i) + (odd sum after i)
odd total  = (odd sum before i)  + (even sum after i)
```

**Keep four running sums**: even and odd sums to the left of `i`, and to the right of `i`. Moving `i` one step
updates them in O(1).

## Approaches

### 1. Removing index i makes every later element change from even to odd index and back; compare even and odd totals using prefix sums before i and suffix sums after i (swapped)

**Complexity.** O(n) time, O(1) space.

<!-- code: parity_sums_swap -->

## The general form

*Remove one element and re-check a sum rule: prefix and suffix sums, noting what the removal shifts.*

- 1664 Ways to Make a Fair Array.
- 724 Find Pivot Index.

## Edge cases

- One element (removing it leaves 0 = 0).

## Related problems

- 724.
