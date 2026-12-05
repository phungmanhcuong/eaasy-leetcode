## The task

A sentence is *circular* if each word's last letter equals the next word's first letter, and the last word's last letter
equals the first word's first letter (case matters). Check it.

## Background

**Check every join.** Each space sits between the end of one word and the start of the next. Also compare the very last
letter with the very first.

## Approaches

### 1. Every space joins two words: the letters on both sides must match; and the last letter must match the first

**Complexity.** O(n).

<!-- code: check_joins -->

## The general form

*Rules about neighbours in a circle: check each pair, including the wrap-around.*

- 2490 Circular Sentence.
- 1859 Sorting the Sentence.

## Edge cases

- One word.
- Upper- and lowercase letters differ.

## Related problems

- 1859.
