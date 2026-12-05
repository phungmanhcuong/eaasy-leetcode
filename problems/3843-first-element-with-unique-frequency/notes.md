## The task

Return the first number (left to right) whose number of appearances is not shared by any other number, or −1.

## Background

**Counts of counts.** Count each value. Then count how many values have each count. A value qualifies when its count belongs to it alone.

## Approaches

### 1. Count each value, then count how many values share each count; return the first value (left to right) whose count no other value has

**Complexity.** O(n).

<!-- code: frequency_of_frequency -->

## The general form

*"Unique frequency": a counter over the counter.*

- 3843 First Element with Unique Frequency.
- 1207 Unique Number of Occurrences.

## Edge cases

- All counts shared (−1).

## Related problems

- 1207.
