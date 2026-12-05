## The task

For a subarray, compute the bitwise AND of its numbers. Return the smallest possible `|AND − target|` over all
subarrays.

## Background

**AND can only switch bits off.** Extending a subarray to the left keeps its AND the same or makes it
smaller, by turning some bits from 1 to 0. A number below 2²⁰ has at most 20 one-bits, so the subarrays
**ending at one index** have at most about 21 different AND values.

**So keep that small set.** At each new number `x`, the new set is `{x}` plus `v & x` for every value `v` in
the previous set. Check each value against the target. This is O(n · 20) instead of O(n²).

**The same trick works for OR** (bits only switch on): 898 (bitwise ORs of subarrays), 2411.

## Approaches

### 1. Keep the set of AND values of all subarrays ending at the current index (at most about 20, since each step can only switch bits off); check each against the target

**Complexity.** O(n · 20) time, O(20) space.

<!-- code: and_values_ending_here -->

## The general form

*AND / OR over all subarrays: only a few different values end at each index.*

- 1521 Find a Value of a Mysterious Function Closest to Target.
- 898 Bitwise ORs of Subarrays.
- 2411 Smallest Subarrays With Maximum Bitwise OR.

## Edge cases

- A single number equal to the target (0).
- A target below every possible AND.

## Related problems

- 898, 2411.
