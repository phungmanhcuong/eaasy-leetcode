## The task

The *cost* of position `i` is how many times the same letter appeared before it; the string's value is the sum of the costs. Replace
every `?` with a letter to make the value as small as possible, and among those, return the alphabetically smallest string.

## Background

**The value only depends on the counts.** A letter used `c` times adds `0 + 1 + … + (c − 1)`. Where the letters stand does not matter.

**Pick letters one at a time.** Each `?` should get the letter used least so far (the one that adds the least). A min-heap of (count,
letter) gives it.

**Then make it smallest.** The chosen letters can go into the `?` spots in any order without changing the value, so put them in sorted
order.

## Approaches

### 1. The cost only depends on how many times each letter is used, so give each '?' the letter used least so far (a heap of (count, letter)); then sort the chosen letters and put them into the '?' spots from left to right

**Complexity.** O(n log 26).

<!-- code: least_used_then_sort -->

## The general form

*Costs that only depend on counts: spread the uses evenly (always take the least used), then arrange for the smallest result.*

- 3081 Replace Question Marks in String to Minimize Its Value.
- 1405 Longest Happy String.

## Edge cases

- No `?` at all.

## Related problems

- 1405.
