## The task

Count the triples `i ≤ j < k` where the substrings `s[i..j]` and `s[j + 1..k]` have the same number of different letters.

## Background

**Fix the split.** For a split after position `j`, the left piece ends at `j` and the right piece starts at `j + 1`, and the two are chosen
independently. Count the left pieces by their number of different letters (grow them leftwards), then grow the right pieces and add the matching
left counts. With `n ≤ 2000` this is about two million steps.

## Approaches

### 1. For every split point, count the left substrings ending there and the right substrings starting after it by their number of different letters (growing them one letter at a time), and add up left count times right count for each number

**Complexity.** O(n²).

<!-- code: counts_per_split -->

## The general form

*Pairs of neighbouring substrings: fix the split point, count each side by a small key, multiply.*

- 4090 Count Magical Substring Pairs I.
- 4091 Count Magical Substring Pairs II.

## Edge cases

- All letters equal (every pair matches).

## Related problems

- 4091.
