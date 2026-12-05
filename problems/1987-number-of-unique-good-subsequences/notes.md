## The task

A subsequence is *good* if it is non-empty and has no leading zeros (`"0"` alone is fine). Count the **different**
good subsequences, modulo 10⁹ + 7.

## Background

**Count distinct subsequences that start with `1`, split by their last digit.** When a new `0` arrives, every
distinct subsequence so far can be extended by it; the results are exactly the distinct subsequences ending in 0
(old ones ending in 0 are reproduced by extending something shorter, so they are not counted twice). So the
"ends with 0" count becomes `ends0 + ends1`. For a `1`, the same, plus the new subsequence `"1"`.

**`"0"` counts once** if the string has any zero.

**Related:** 940 (distinct subsequences II: the same "replace, don't add" trick).

## Approaches

### 1. Count distinct subsequences starting with 1, split by their last digit; each new digit extends all of them (and a 1 can start a new one); add 1 if a lone 0 exists

**Complexity.** O(n) time, O(1) space.

<!-- code: ends_with_counts -->

## The general form

*Count distinct subsequences: track the count by last character; a new character replaces its own count.*

- 1987 Number of Unique Good Subsequences.
- 940 Distinct Subsequences II.

## Edge cases

- Only zeros (just `"0"`).

## Related problems

- 940.
