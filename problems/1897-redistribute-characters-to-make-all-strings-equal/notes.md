## The task

You may move any letter from one word to any position in another word, as often as you like. Can all the words
become equal?

## Background

**Letters can go anywhere, so only the totals matter.** All words can be equal exactly when each letter's total
count can be split evenly over the `n` words.

## Approaches

### 1. Letters can move freely between words, so it works exactly when every letter's total count splits evenly into n words

**Complexity.** O(total length).

<!-- code: letter_counts -->

## The general form

*Free rearrangement: only the counts matter.*

- 1897 Redistribute Characters to Make All Strings Equal.
- 1460 Make Two Arrays Equal by Reversing Subarrays.

## Edge cases

- One word (always true).

## Related problems

- 1460.
