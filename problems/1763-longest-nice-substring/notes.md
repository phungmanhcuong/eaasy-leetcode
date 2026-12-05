## The task

A string is *nice* if every letter in it appears in both lower and upper case (`"aAa"` is nice, `"aB"` is not).
Return the longest nice substring (the earliest one on ties), or `""`.

## Background

**Some letters can never be used.** If a letter's other case does not appear anywhere in the string, no nice
substring can contain it. So the answer lies completely to the left or to the right of that letter.

**Divide and conquer.** Split the string at such a letter and solve both sides the same way. A piece with no
such letter is nice as a whole. Each split removes a letter, and there are only 52 letters, so the depth stays
small.

**Simple alternative:** with at most 100 letters, checking every substring (O(n³), or O(n²) with running case
masks) is also fine.

**Related:** 395 (longest substring with at least k repeating characters: the same "split at a useless letter"
idea).

## Approaches

### 1. A letter whose other case is missing can never be inside a nice substring; split the string at it and solve each piece; a piece with no such letter is nice as a whole

**Complexity.** About O(n · 26).

<!-- code: split_at_bad_letter -->

## The general form

See problem 395: split at an item that can never be part of the answer.

- 1763 Longest Nice Substring.
- 395 Longest Substring with At Least K Repeating Characters.

## Edge cases

- No nice substring (`""`).
- Ties (keep the earlier one).

## Related problems

- 395.
