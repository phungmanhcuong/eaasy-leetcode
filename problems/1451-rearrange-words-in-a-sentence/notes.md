## The task

A sentence starts with a capital letter and has single spaces. Rearrange its words by increasing length;
words of the same length keep their original order. The result must again start with a capital letter (and
have no other capitals).

## Background

**A stable sort does exactly this.** A sorting method is *stable* if items that compare equal stay in their
original order. Java's `Arrays.sort` for objects and Python's `sorted` are stable, so sorting by length is
enough.

**Fix the capital letter.** Lower-case everything first (the old first word may move), then capitalise the
new first word.

## Approaches

### 1. Lower-case the first word, sort the words by length with a stable sort (equal lengths keep their order), capitalise the new first word

**Complexity.** O(n log n).

<!-- code: stable_sort -->

## The general form

*Sort by one key while keeping the original order for ties: a stable sort.*

- 1451 Rearrange Words in a Sentence.
- 1636 Sort Array by Increasing Frequency.

## Edge cases

- One word.
- The first word being the shortest (it stays first).

## Related problems

- 1636.
