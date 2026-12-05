## The task

Person `x` sends a friend request to person `y` (`x ≠ y`) unless one of these holds:
`age[y] ≤ 0.5 · age[x] + 7`, or `age[y] > age[x]`, or (`age[y] > 100` and `age[x] < 100`). Count the requests
sent.

## Background

**Simplify the rules first.** The third rule is implied by the second (`y > 100 > x` means `y > x`), so a
request is sent exactly when

```text
0.5 · age[x] + 7  <  age[y]  ≤  age[x]
```

Consequences worth noticing: the interval is empty for `age[x] ≤ 14` (nobody aged 14 or less sends anything),
and people of the same age (15 and above) send requests to each other.

**Avoid fractions.** `age[y] ≤ 0.5·age[x] + 7` is `2·age[y] ≤ age[x] + 14`: exact integer arithmetic.

**Approach 1: count by age.** Ages lie in `1 … 120`: a tiny key range. Count how many people have each age,
then examine every **pair of ages** `(x, y)` once: if the rule allows it, `count[x] · count[y]` requests are
sent; for `x = y` subtract `count[x]` (no one sends a request to themselves, leaving `c·(c − 1)`).
O(n + 120²): independent of how the 2·10⁴ people are distributed.

**Approach 2: sort and search.** After sorting, the receivers of a person of age `x` form a contiguous block:
ages in `((x + 14)/2, x]`. Two binary searches give its ends; subtract 1 for the sender. O(n log n). A sliding
window (both ends move right as `x` grows) gives O(n) after sorting.

**The lesson.** *When values come from a small range, count the values and work on pairs of buckets instead of
pairs of elements*: 1010 (pairs of songs by remainder), 1512 (number of good pairs), 2364, and counting sort
in general.

## Approaches

### 1. Bucket the people by age (1..120) and test every pair of ages once

**Complexity.** O(n + A²) time for an age range `A`, O(A) space.

**Choose it when** asked this question.

<!-- code: count_by_age -->

### 2. Sort; for each person binary-search the range of ages they would send a request to

**Complexity.** O(n log n) time.

**Choose it when** the key range is large.

<!-- code: sort_and_binary_search -->

## The general form

*Count pairs satisfying a condition on their keys: bucket by key when the key range is small.*

- 825 Friends Of Appropriate Ages (ages 1-120).
- 1010 Pairs of Songs With Total Durations Divisible by 60 (remainders 0-59).
- 1512 Number of Good Pairs (equal values).
- 532 K-diff Pairs in an Array, 2006.
- 493 Reverse Pairs (large keys: merge sort).

## Edge cases

- Ages 14 and below (no requests sent).
- Several people of the same age (each pair sends two requests).
- A single person.

## Related problems

- 1010 Pairs of Songs With Total Durations Divisible by 60, 1512 Number of Good Pairs, 532.
