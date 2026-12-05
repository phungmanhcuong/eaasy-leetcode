## The task

Decide whether the capital letters in a word are used correctly: all letters are capitals (`USA`), or none is
(`leetcode`), or only the first one is (`Google`).

## Background

**Reduce the three rules to one number.** Count the capital letters:

```text
0 capitals                         → valid
all letters are capitals           → valid
exactly 1, and it is the first     → valid
anything else                      → invalid
```

One pass, one counter. Stating the rules as conditions on a count avoids a tangle of position checks.

**Or compare with the canonical forms.** A valid word equals its upper-case form, its lower-case form, or its
capitalised form. Three comparisons after building three strings: simple and obviously complete.

An equivalent scan uses the first two letters to decide which rule the rest must follow (if the second letter
is a capital, everything must be; otherwise everything after the first must be lower case). It is correct and
easy to get subtly wrong for one-letter words.

**The habit worth taking away:** when a specification lists a few allowed shapes, either *normalise and compare*
or *summarise the input by a statistic that separates the shapes*.

## Approaches

### 1. Count the capitals: none, all, or exactly one at the front

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: count_capitals -->

### 2. Compare the word with its three allowed forms

**Complexity.** O(n) time and space.

**Choose it when** a one-liner is acceptable.

<!-- code: compare_with_forms -->

## The general form

*Check a string against a small set of allowed patterns:*

- 520 Detect Capital.
- 125 Valid Palindrome, 680 (normalise, then compare).
- 468 Validate IP Address, 65 Valid Number (rule lists; a state machine when they grow).
- 1108, 709 To Lower Case (normalising transformations).
- 2129 Capitalize the Title (apply the capitalisation rules).

## Edge cases

- A single letter, in either case.
- Two capitals followed by lower-case letters.
- A capital only in the middle or at the end.

## Related problems

- 709 To Lower Case, 2129 Capitalize the Title, 125 Valid Palindrome, 917 Reverse Only Letters.
