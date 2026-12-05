## The task

You have a bag of letters (each can be used once) and a score for every letter. Choose some of the given
words, each at most once, that can all be spelled together from the bag. Return the highest total score.

## Background

**A small subset search.** There are at most 14 words, so there are at most 2¹⁴ = 16,384 sets of words.
Trying them all is fast.

**Backtracking with a letter budget.** Go through the words one by one. For each word there are two
choices:

- **skip it**;
- **take it**, if the letters still in the bag can spell it. Remove its letters, continue with the next
  word, then put the letters back.

Keep the best total seen.

**Why greedy fails.** Picking the word with the highest score first can use up letters that two other words
need, and those two together may be worth more (example 6).

**The same pattern, "choose a subset under a resource limit":** 1239 (no shared letters), 473 / 698 (sides
of a square, equal parts), 1125 (cover all skills), 0/1 knapsack.

## Approaches

### 1. For each word decide to skip it or take it if the remaining letters allow; keep the best score

**Complexity.** O(2ⁿ · L) in the worst case, where L is the word length.

<!-- code: backtracking_over_words -->

## The general form

*Choose a subset of items that share a limited supply of resources.*

- 1255 Maximum Score Words Formed by Letters.
- 1239 Maximum Length of a Concatenated String with Unique Characters.
- 1125 Smallest Sufficient Team.
- 416 / 0-1 knapsack.

## Edge cases

- No word can be formed (0).
- The same word listed twice.
- A high-scoring word that blocks two others.

## Related problems

- 1239, 1125, 1160.
