## The task

Using digits from the array (each at most as often as it appears), list every 3-digit even number with no leading zero,
in increasing order.

## Background

**Try the answers instead of the digits.** There are only 450 even 3-digit numbers. For each, check that the array has
enough of each digit it uses. Going in order gives a sorted list with no duplicates for free.

## Approaches

### 1. Try every even number from 100 to 998; keep it if the digits it needs are available in the counts

**Complexity.** O(450 · 10).

<!-- code: check_each_number -->

## The general form

*Few possible answers: test each one instead of building them.*

- 2094 Finding 3-Digit Even Numbers.
- 1291 Sequential Digits.

## Edge cases

- Repeated digits.
- No even digit (empty list).

## Related problems

- 1291.
