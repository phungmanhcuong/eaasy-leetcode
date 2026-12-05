## The task

Pick two different words, swap their first letters, and get two new words. The pair is valid if **neither** new word is
in the original list. Count the valid ordered pairs (the name is "word1 word2").

## Background

**Only the first letter and the rest matter.** Group the words by first letter, storing the rest (the *suffix*).

**When does a swap fail?** Swapping words from groups `a` and `b` turns suffix `x` from group `a` into `b + x`. That
already exists exactly when `x` is also in group `b`. So only suffixes that are in **one** of the two groups can take part.

**Counting.** For letters `a` and `b`: `(suffixes only in a) × (suffixes only in b)` valid pairs, times 2 for the two
orders. Two words with the same first letter never work (the swap changes nothing). With 26 letters, that is at most 325
letter pairs.

## Approaches

### 1. Group the words by first letter, keeping the rest of each word; for two first letters a and b, a swap works for suffixes that are in a's group but not b's, and the other way round; add 2 * (only in a) * (only in b) for every pair of letters

**Complexity.** O(n · L + 26² · n).

<!-- code: suffix_groups -->

## The general form

*Pair counting across groups: group by a small key, count what is unique to each group, multiply.*

- 2306 Naming a Company.
- 1178 Number of Valid Words for Each Puzzle.

## Edge cases

- Same first letter (never valid).
- Shared suffixes.

## Related problems

- 1178.
