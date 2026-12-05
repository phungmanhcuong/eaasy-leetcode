## The task

If `nums[b]` divides `nums[a]`, you may replace `nums[a]` with `nums[b]`. Repeat as you like. Return the smallest possible sum.

## Background

**What a number can become.** A number `x` can become any array value that divides it. Doing this again only gives divisors of divisors, which still
divide `x`, and the values in the array never grow. So the best is the smallest array value that divides `x`.

**Find it for every value at once.** Go through the values present from small to large, and stamp each one on all its multiples that have nothing yet.
This is like a sieve and costs about `V log V`.

## Approaches

### 1. Every number can be turned into any value of the array that divides it, and no further; so each number becomes the smallest array value dividing it; walk the present values from small to large and stamp them on all their multiples that have no value yet

**Complexity.** O(V log V + n), with `V = max(nums)`.

<!-- code: smallest_divisor_present -->

## The general form

*"Smallest item of a set that divides x" for many x: sieve over multiples of the set's items.*

- 3927 Minimize Array Sum Using Divisible Replacements.
- 2709 Greatest Common Divisor Traversal.

## Edge cases

- A 1 in the array (everything becomes 1).

## Related problems

- 2709.
