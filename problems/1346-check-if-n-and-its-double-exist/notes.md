## The task

Are there two **different** positions `i ≠ j` with `arr[i] == 2 · arr[j]`?

## Background

**Remember what you have seen.** Walk the array with a set of earlier values. For each new value `x`, it
forms a pair if an earlier value is `2x` (x is the half) or `x / 2` (x is the double, only when `x` is
even). Checking both directions means the order of the pair does not matter.

**Zero is the tricky case.** `0 = 2 · 0`, but it needs **two** zeros: one zero alone is not a pair. Checking
only **earlier** values handles this automatically: the second zero finds the first.

**Related:** 1 (two sum: the same "seen set" idea), 954 (pair up every element with its double), 2007.

## Approaches

### 1. For each value check whether its double or (if even) its half was seen before

**Complexity.** O(n) time and space.

<!-- code: seen_set -->

## The general form

*Find a pair with a relation: check each new item against a set of earlier items.*

- 1346 Check If N and Its Double Exist.
- 1 Two Sum.
- 954 Array of Doubled Pairs.

## Edge cases

- A single zero (false) versus two zeros (true).
- Negative numbers.
- The double appearing before the half.

## Related problems

- 1, 954.
