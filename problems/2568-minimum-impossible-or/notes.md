## The task

A positive number is *expressible* if it is the OR of some numbers from the array. Return the smallest number that is not
expressible.

## Background

**Powers of 2 are the bottleneck.** A power of 2 has a single 1-bit, so the only way to make it with OR is to have that
exact number in the array. And if every power of 2 below some value is present, every number below that value can be built
from them. So the answer is the smallest power of 2 missing from the array.

## Approaches

### 1. Every value that can be built by OR is a mix of bits that appear; the first value you cannot build is the smallest power of 2 not in the array

**Complexity.** O(n).

<!-- code: smallest_missing_power -->

## The general form

*"Smallest value you cannot build": find the building blocks that cannot be made from others.*

- 2568 Minimum Impossible OR.
- 330 Patching Array.

## Edge cases

- 1 is missing (answer 1).

## Related problems

- 330.
