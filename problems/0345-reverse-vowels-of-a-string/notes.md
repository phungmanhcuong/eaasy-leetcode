## The task

Reverse only the vowels of a string (`a, e, i, o, u` in both cases); all other characters keep their positions.

## Background

Problem 344 (reverse a string) with a **filter**: the two converging pointers only stop on characters that take
part.

```text
lo skips forward over non-vowels;  hi skips backward over non-vowels;
when both stand on vowels: swap them and move both.
```

Written as a three-way branch (advance `lo`, or retreat `hi`, or swap), each loop iteration moves at least one
pointer, and no inner `while` loops with their own bounds checks are needed. That shape avoids the usual bug of
nested skip loops running past each other.

**Reversing a subsequence.** Seen differently: take the subsequence of vowels, reverse it, and put it back into
the same positions. "Collect, then refill" does exactly that in two passes and is the form that generalises
when the selected elements must be **reordered in another way** (problem 2785 sorts the vowels instead).

**Details.** Vowels are case-sensitive characters: `'A'` and `'a'` are both vowels and are different characters,
each moved as it is. Strings are immutable in Java and Python, so the work happens in a character array or a
list, and the result is built at the end.

## Approaches

### 1. Two pointers from both ends: skip consonants, swap vowels

**Complexity.** O(n) time; O(n) for the mutable copy of the string.

**Choose it when** asked this question.

<!-- code: two_pointers -->

### 2. Collect the vowels, then write them back in reverse order

**Complexity.** O(n) time and space.

**Choose it when** the selected characters need another rearrangement than a reversal.

<!-- code: collect_and_refill -->

## The general form

See the two-pointer table in [problem 344](../0344-reverse-string/README.md). *Rearrange only the elements that
pass a filter, leaving the others in place:*

- 345 Reverse Vowels of a String (reverse them).
- 917 Reverse Only Letters (the same with "is a letter").
- 2785 Sort Vowels in a String (sort them).
- 905 Sort Array By Parity, 922 (place by a property).
- 125 Valid Palindrome (skip non-alphanumerics, compare instead of swap).

## Edge cases

- No vowels; one vowel.
- Upper-case vowels.
- Spaces and punctuation.

## Related problems

- 344 Reverse String, 917 Reverse Only Letters, 2785 Sort Vowels in a String, 125 Valid Palindrome.
