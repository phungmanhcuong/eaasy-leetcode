## The task

While numbers are left: if there are at least two, write the first and the last side by side (like 7 and 52 → 752), add
that to the total and remove both; if only one is left, add it and remove it. Return the total.

## Background

**Two pointers from both ends.** Joining two numbers means `first · 10^(digits of last) + last`.

## Approaches

### 1. Take the first and last numbers, write them side by side as one number and add it; move inwards; a middle number left alone is added as it is

**Complexity.** O(n log max).

<!-- code: join_ends -->

## The general form

*Process pairs from both ends: two pointers moving inwards.*

- 2562 Find the Array Concatenation Value.
- 2491 Divide Players Into Teams of Equal Skill.

## Edge cases

- An odd count (the middle number alone).

## Related problems

- 2491.
