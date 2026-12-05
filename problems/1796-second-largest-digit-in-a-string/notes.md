## The task

Return the second largest **different** digit in the string, or −1.

## Background

**Keep the top two different digits** while scanning. A digit equal to the largest does not count as second.

## Approaches

### 1. Scan the digits keeping the largest and the second largest different digit

**Complexity.** O(n).

<!-- code: two_largest_digits -->

## The general form

*Second largest distinct value: track the top two, skipping repeats of the top.*

- 1796 Second Largest Digit in a String.
- 414 Third Maximum Number.

## Edge cases

- One distinct digit, or none (−1).

## Related problems

- 414.
