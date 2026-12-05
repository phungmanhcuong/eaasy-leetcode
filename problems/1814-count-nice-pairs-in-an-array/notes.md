## The task

`rev(x)` reverses the digits of `x`. A pair `i < j` is *nice* if `nums[i] + rev(nums[j]) = nums[j] + rev(nums[i])`.
Count the nice pairs, modulo 10⁹ + 7.

## Background

**Move everything about `i` to one side.** The condition is the same as

```text
nums[i] − rev(nums[i]) = nums[j] − rev(nums[j])
```

So compute the key `x − rev(x)` for every number, and count pairs with **equal keys** (each new number pairs
with every earlier number that had the same key).

## Approaches

### 1. nums[i] + rev(nums[j]) == nums[j] + rev(nums[i]) is the same as nums[i] - rev(nums[i]) == nums[j] - rev(nums[j]); count pairs with equal keys

**Complexity.** O(n · digits).

<!-- code: difference_counts -->

## The general form

*A condition on a pair that separates into "f(i) = f(j)": count equal keys.*

- 1814 Count Nice Pairs in an Array.
- 1512 Number of Good Pairs.
- 2364 Count Number of Bad Pairs.

## Edge cases

- One number (0).

## Related problems

- 1512, 2364.
