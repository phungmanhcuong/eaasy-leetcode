## The task

Two sentences are *similar* if you can insert one sentence (any number of whole words, possibly none) into one of
them to get the other. Are they similar?

## Background

**The shorter sentence must be the longer one with a block of words taken out of it.** So the shorter sentence
splits into a part that matches the **start** of the longer one and a part that matches the **end**.

**Match greedily from both ends.** Count the words that match at the front, then the words that match at the back
(without reusing the front ones). If together they cover the whole shorter sentence, the answer is yes.

**Whole words only.** `"Luky"` vs `"Lucccky"` is false: letters inside a word do not count.

## Approaches

### 1. Split into words; match as many words as possible at the start and at the end; the shorter sentence must be fully covered

**Complexity.** O(n).

<!-- code: prefix_suffix_words -->

## The general form

*"Is A equal to B with one block inserted?": match the common prefix and suffix.*

- 1813 Sentence Similarity III.
- 1790 Check if One String Swap Can Make Strings Equal.

## Edge cases

- Inserting at the very front or end.
- Equal sentences.

## Related problems

- 1790.
