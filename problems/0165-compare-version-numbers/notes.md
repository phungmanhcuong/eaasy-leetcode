## The task

Compare two version strings such as `"1.10"` and `"1.2"`. A version is a list of revision numbers separated by
dots; compare revision by revision from the left, as **numbers** (leading zeros do not count), treating missing
revisions as 0. Return −1, 0 or 1.

## Background

**Compare component by component (lexicographic order on lists).** Two sequences are compared by their first
position that differs; if one runs out, it is padded. This is the same order as dictionary order on words, with
integers as the "letters" and 0 as the padding.

**Why comparing the strings as text is wrong.** As text, `"1.9" > "1.10"` (because `'9' > '1'`) and
`"1.01" ≠ "1.1"`. The revisions must be converted to integers first: 9 < 10, and 01 = 1. This is the classic
"natural sort" pitfall: file names `file2`, `file10`; version numbers; IP addresses.

**Different lengths.** `"1.0"` equals `"1.0.0.0"`: the shorter list is padded with zeros. So the loop runs to
the *longer* length and reads 0 for a missing part; it does not stop at the shorter one.

**Two details of the library route.**

- In Java `split` takes a regular expression, and `.` means "any character": `split(".")` returns an empty
  array. Escape it: `split("\\.")`.
- `Integer.parseInt("001")` and `int("001")` already ignore leading zeros. The revisions fit in 32 bits by the
  problem's guarantee.

**Without splitting.** Walk both strings with one index each, reading one number per step: the digit-accumulation
loop of problem 8, up to the next dot. A string that has ended yields 0. No arrays are created.

## Approaches

### 1. Split on dots, compare part by part (missing parts count as 0)

**Complexity.** O(m + n) time and space.

**Choose it when** writing real code.

<!-- code: split_compare -->

### 2. Parse both strings in step, without splitting

**Complexity.** O(m + n) time, O(1) extra space.

**Choose it when** asked for constant memory or for no library tokenising.

<!-- code: two_pointers -->

## The general form

*Compare two things by a sequence of keys, most significant first:*

- 165 Compare Version Numbers: integers with zero padding.
- 937 Reorder Data in Log Files, 179 Largest Number, 1636 Sort Array by Increasing Frequency: sorting with
  composite keys.
- 2 / 67 / 415 number addition: the same "walk two sequences in step, a finished one yields 0" loop.
- 14 Longest Common Prefix: where two sequences first differ.

## Edge cases

- Leading zeros in a revision.
- Different numbers of revisions with trailing zeros.
- Multi-digit revisions (9 against 10).
- A difference only in the last revision of the longer version.

## Related problems

- 8 String to Integer (atoi), 415 Add Strings, 179 Largest Number, 468 Validate IP Address.
