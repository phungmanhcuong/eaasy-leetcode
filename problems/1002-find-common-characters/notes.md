## The task

Return every character that appears in **all** the given words, **with multiplicity**: a letter occurring at
least `m` times in every word appears `m` times in the answer. Any order.

## Background

**Intersection of multisets.** A word is a multiset of letters. The intersection of multisets keeps each
element with the **minimum** of its counts:

```text
common[c] = min over words of count_word[c]
```

One pass per word (26 counters), then expand the counts.

**Minimum vs. maximum.** Compare [problem 916](../0916-word-subsets/README.md), where the *requirements* of
several words were merged with the per-letter **maximum** (a union of multisets). The two operations are
`&` and `|` on Python `Counter`s.

**Initial value.** Start from the first word's counts (or from +∞) so that the first `min` does not zero
everything.

## Approaches

### 1. For every letter take the minimum of its counts over all words; output it that many times

**Complexity.** O(total letters) time, O(1) space.

<!-- code: min_counts -->

## The general form

See [problem 916](../0916-word-subsets/README.md): letter-count vectors combined coordinate-wise.

- 1002 Find Common Characters (minimum = intersection).
- 916 Word Subsets (maximum = union of requirements).
- 350 Intersection of Two Arrays II (multiset intersection of numbers).
- 383 Ransom Note, 1160 Find Words That Can Be Formed by Characters (containment).

## Edge cases

- A single word (all its letters).
- No common letter (empty).
- A letter with different counts in different words.

## Related problems

- 350 Intersection of Two Arrays II, 916 Word Subsets, 242 Valid Anagram.
