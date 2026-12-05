## The task

Is there a 2-letter substring of `s` that also appears in `s` reversed?

## Background

**A piece of the reversed string is a piece of `s` read backwards.** So collect all 2-letter pieces of `s` and check whether any of them,
read backwards, is also in the collection. (A piece like `"ee"` matches itself.)

## Approaches

### 1. Put every two-letter piece of s into a set; check whether some piece, read backwards, is also in it

**Complexity.** O(n).

<!-- code: pair_set -->

## The general form

*Substrings of the reverse: they are reversed substrings of the original.*

- 3083 Existence of a Substring in a String and Its Reverse.
- 1876 Substrings of Size Three with Distinct Characters.

## Edge cases

- A doubled letter like `"ee"`.

## Related problems

- 1876.
