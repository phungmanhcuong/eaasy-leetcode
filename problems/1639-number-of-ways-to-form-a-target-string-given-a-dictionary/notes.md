## The task

All words have the same length. Build `target` letter by letter: each letter is taken from column `k` of some
word, and the columns used must strictly increase (after using column `k`, every column up to `k` is gone for
all words). Count the ways, modulo 10⁹ + 7.

## Background

**Which word does not matter, only the column.** For column `k`, what matters is how many words have each
letter there. Count that once.

**DP over (target letters built, columns used).** Go through the columns left to right. Each column is either
skipped, or supplies the next target letter, in `count[k][that letter]` ways:

```text
ways[i] += ways[i − 1] · count[k][target[i − 1]]
```

Updating `i` from high to low lets one array hold both the old and the new values, as in a 0/1 knapsack.

**Size.** 1,000 columns × 1,000 target letters = 10⁶ steps.

**Related:** 115 (distinct subsequences: the same DP with one string instead of columns of counts).

## Approaches

### 1. Count how many words have each letter in each column; ways[i] = ways to build the first i target letters using the columns seen so far; each column either is skipped or supplies the next letter

**Complexity.** O(columns · target + words · columns) time.

<!-- code: dp_columns -->

## The general form

*Pick items in increasing position to spell a target: subsequence-counting DP (with weights).*

- 1639 Number of Ways to Form a Target String Given a Dictionary.
- 115 Distinct Subsequences.

## Edge cases

- Target longer than the words (0).
- A letter missing from a column.

## Related problems

- 115.
