## The task

For each index `i`, remove `words[i]`. Then, among neighbouring words in what is left, return the longest common prefix.

## Background

**Removing one word changes only its pairs.** The pairs (i − 1, i) and (i, i + 1) disappear, and the new pair (i − 1, i + 1) appears. Every other
neighbour pair stays.

**The best of the rest.** A prefix maximum over pairs before `i − 1` and a suffix maximum over pairs after `i` give it in O(1). Only the new pair needs
a fresh comparison.

## Approaches

### 1. Compute the common prefix of every neighbour pair; removing word i loses its two pairs and adds the pair (i - 1, i + 1); the best of the rest comes from prefix and suffix maximums

**Complexity.** O(S), the total length of the words.

<!-- code: neighbour_pairs -->

## The general form

*"Remove one item and ask about neighbour pairs": only the pairs around it change; prefix and suffix maximums cover the rest.*

- 3598 Longest Common Prefix Between Adjacent Strings After Removals.
- 3485 Longest Common Prefix of K Strings After Removal.

## Edge cases

- One or two words (0).

## Related problems

- 3485.
