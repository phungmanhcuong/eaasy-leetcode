## The task

Decide whether swapping **exactly two** letters (at two different positions) of `s` gives `goal`.

## Background

**List the mismatching positions.** One swap changes at most two positions, so:

| Mismatches | Verdict |
|---|---|
| different lengths | false |
| 0 (equal strings) | true iff some letter occurs twice (swap two equal letters: nothing changes) |
| 1 | false |
| 2, at `i` and `j` | true iff `s[i] == goal[j]` and `s[j] == goal[i]` |
| 3 or more | false |

**The trap is "exactly".** A swap **must** be made. For equal strings that is only harmless when two positions
hold the same letter (`"aa"` → true, `"ab"` → false). A repeated letter exists iff the number of distinct
letters is smaller than the length (with 26 letters, any string longer than 26 has one).

**Early exit.** Stop at the third mismatch.

**Related questions.** 1790 (at most one swap on exactly one of the strings: the same table with 0 mismatches
accepted outright), 839 (similar strings: 0 or 2 mismatches among anagrams), 161 (one edit: insert, delete or
replace).

## Approaches

### 1. Equal strings need a repeated letter; otherwise exactly two mismatches that mirror each other

**Complexity.** O(n) time, O(1) space.

<!-- code: compare_mismatches -->

## The general form

*Can one bounded edit turn A into B: collect the differences and case-split on their number.*

- 859 Buddy Strings (exactly one swap).
- 1790 Check if One String Swap Can Make Strings Equal (at most one swap).
- 161 One Edit Distance, 680 Valid Palindrome II (one deletion).
- 839 Similar String Groups.
- 2531 Make Number of Distinct Characters Equal (one swap between two strings).

## Edge cases

- Equal strings with and without a repeated letter.
- A single letter (no swap possible).
- Two mismatches that are not mirror images.
- Different lengths.

## Related problems

- 1790, 839 Similar String Groups, 161 One Edit Distance.
