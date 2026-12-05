## The task

The *conversion* of a prefix adds to each number the largest number up to it. The *score* of a prefix is the sum of its
conversion. Return the score of every prefix.

## Background

**Everything is a running total.** Keep the largest number so far; each number's converted value is itself plus that
largest. The score of each prefix is the running sum of those values. Sums can pass 32 bits.

## Approaches

### 1. Keep the running maximum; each number's conversion is itself plus that maximum; the answers are the running sums of the conversions

**Complexity.** O(n).

<!-- code: running -->

## The general form

*Prefix questions: update running values (max, sum) as you go.*

- 2640 Find the Score of All Prefixes of an Array.
- 1480 Running Sum of 1d Array.

## Edge cases

- Large sums (64 bits).

## Related problems

- 1480.
