## The task

Join the words in order. Each new word goes either on the right or on the left of what you have. When the touching letters
are equal, one of them is dropped. Return the shortest possible final length.

## Background

**Only the end letters matter.** Whether a later join saves a letter depends only on the first and last letter of the
string built so far. So keep, for every (first letter, last letter) pair, the shortest length reachable. There are only
26 × 26 such pairs.

**Each word gives two moves:**

- On the right: the last letter becomes the word's last letter; save 1 if the old last letter equals the word's first.
- On the left: the first letter becomes the word's first letter; save 1 if the word's last letter equals the old first.

## Approaches

### 1. Only the first and last letters of the joined string matter for later joins; keep the shortest length for each (first, last) pair and add each word on the left or the right

**Complexity.** O(n · 26²).

<!-- code: first_last_dp -->

## The general form

*Joining pieces where only the ends interact: DP on the end letters.*

- 2746 Decremental String Concatenation.
- 2800 Shortest String That Contains Three Strings.

## Edge cases

- One word.

## Related problems

- 2800.
