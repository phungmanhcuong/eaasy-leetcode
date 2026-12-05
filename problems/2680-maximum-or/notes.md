## The task

You may multiply numbers by 2, `k` times in total. Return the largest possible OR of the whole array.

## Background

**Put all doublings on one number.** Doubling `k` times shifts a number left by `k` bits. The highest bit of the OR is what
matters most, and giving all `k` shifts to one number pushes its top bit the highest. Splitting them can never beat that.

**Which number?** Try each one. The OR of everything else comes from a prefix OR (everything before it) and a suffix OR
(everything after it).

## Approaches

### 1. All k doublings should go to one number (the highest bit matters most); try each number: OR of everything before it, that number shifted left by k, and OR of everything after it

**Complexity.** O(n).

<!-- code: shift_one_number -->

## The general form

*"Everything except item i": prefix and suffix totals.*

- 2680 Maximum OR.
- 238 Product of Array Except Self.

## Edge cases

- One number.
- Results above 32 bits.

## Related problems

- 238.
