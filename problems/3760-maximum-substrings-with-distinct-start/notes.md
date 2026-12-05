## The task

Split the string into pieces so that every piece starts with a different letter. Return the most pieces possible.

## Background

**One piece per different letter.** Two pieces cannot start with the same letter, so there are at most as many pieces as different letters. Cutting just
before the first copy of each letter reaches exactly that many.

## Approaches

### 1. Each piece must start with a different letter, so there can be at most one piece per different letter; cutting right before the first copy of each letter reaches that many

**Complexity.** O(n).

<!-- code: distinct_letters -->

## The general form

*Look for the obvious upper limit, then show it can be reached.*

- 3760 Maximum Substrings With Distinct Start.
- 2405 Optimal Partition of String.

## Edge cases

- One repeated letter (1).

## Related problems

- 2405.
