## The task

Decide whether a string is a palindrome when only its letters and digits are considered and upper and lower case
are treated as equal.

## Background

**Two pointers from both ends.** A palindrome check compares position `k` from the left with position `k` from
the right. Two indices moving towards each other do that in one pass with no extra memory. (This is the simplest
use of the opposite-ends pattern; in problems 11 and 15 the same two indices carried an elimination argument.)

**Filtering inside the loop.** The characters that do not count can be removed first (a new string, O(n) memory)
or **skipped as they are met**. The skipping version has one structural pitfall: the bounds. A form that is easy
to get right advances *one* pointer per loop round and lets the single loop condition `lo < hi` guard
everything:

```text
if left character does not count:    lo += 1
elif right character does not count: hi −= 1
else: compare; move both
```

Inner `while` loops that skip several characters at once need `lo < hi` repeated in each of them, or they run
past the other pointer on strings like `".,"`.

**What counts.** The statement says *alphanumeric*: letters **and digits**. `"0P"` is not a palindrome. Use the
library predicates (`isalnum`, `Character.isLetterOrDigit`); hand-written range tests tend to forget the digits.

## Approaches

### 1. Two pointers, skipping what does not count

**Complexity.** Each pointer moves at most n steps: O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: two_pointers -->

### 2. Clean the string, compare with its reverse

**Complexity.** O(n) time, O(n) space.

**Choose it when** clarity is preferred; two lines in Python.

<!-- code: filter_reverse -->

## The general form

*Compare a sequence with its mirror by walking in from both ends:*

- 125 Valid Palindrome: with a filter.
- 680 Valid Palindrome II: one deletion allowed: on the first mismatch try skipping either side.
- 9 Palindrome Number, 234 Palindrome Linked List: when one end is not directly reachable, reverse half.
- 344 Reverse String, 345 Reverse Vowels: the same two pointers, swapping instead of comparing.
- 5 Longest Palindromic Substring: the walk goes outwards from a centre instead.

## Edge cases

- Nothing that counts (empty after filtering): a palindrome.
- Digits; a digit against a letter.
- Punctuation at the ends and several in a row.
- Case differences.

## Related problems

- 680 Valid Palindrome II, 9 Palindrome Number, 234 Palindrome Linked List, 344 Reverse String.
