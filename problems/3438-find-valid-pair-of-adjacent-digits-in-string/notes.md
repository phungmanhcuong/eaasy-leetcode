## The task

Find the first pair of neighbouring digits that are different, where each digit appears in the whole string exactly as many times as its value.
Return the pair, or an empty string.

## Background

**Count first, then scan.** One pass counts the digits; a second pass checks each neighbour pair.

## Approaches

### 1. Count each digit; then return the first neighbour pair of two different digits where each digit appears exactly as many times as its own value

**Complexity.** O(n).

<!-- code: count_then_scan -->

## The general form

*Conditions on whole-string counts: count first, then scan.*

- 3438 Find Valid Pair of Adjacent Digits in String.
- 387 First Unique Character in a String.

## Edge cases

- No valid pair (empty string).

## Related problems

- 387.
