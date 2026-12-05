## The task

Return the length of the longest substring in which each vowel (`a e i o u`) appears an **even** number of
times (zero counts as even).

## Background

**Only "even or odd" matters for each vowel.** Five vowels → five yes/no values → a 5-bit number (a mask). As
you read the string, flip the vowel's bit each time you see it.

**Equal masks mean "even in between".** If the mask after position `i` equals the mask after position `j`,
then between them every vowel was flipped an even number of times. So the longest good substring ending at
`j` starts right after the **first** place that mask appeared.

Store the first position of each of the 32 masks (the empty prefix has mask 0 at position −1). One pass.

**This is the prefix-sum trick with XOR** instead of addition: 525 (contiguous array), 1177, 1915 (wonderful
substrings), 1542.

## Approaches

### 1. Keep a 5-bit mask of vowel parities; the longest substring with all vowels even is between two equal masks, so remember where each mask first appeared

**Complexity.** O(n) time, O(32) space.

<!-- code: parity_mask_first_seen -->

## The general form

See [problem 1177](../1177-can-make-palindrome-from-substring/README.md): parity masks over prefixes.

- 1371 Find the Longest Substring Containing Vowels in Even Counts.
- 1915 Number of Wonderful Substrings.
- 1542 Find Longest Awesome Substring.
- 525 Contiguous Array.

## Edge cases

- No vowels (the whole string).
- A single vowel (0).
- Good substrings touching both ends.

## Related problems

- 1915, 1542, 525.
