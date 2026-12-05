## The task

You may change letters of `sub`: each allowed swap `[old, new]` turns `old` into `new`, and each letter of `sub` can be
changed at most once. Can `sub` then appear somewhere in `s`?

## Background

**Try every place.** For each start position in `s`, compare letter by letter: a letter of `sub` fits if it already
equals the letter in `s`, or if swapping it to that letter is allowed.

**A 128 × 128 table of allowed swaps** makes each check O(1).

## Approaches

### 1. Store which letter swaps are allowed in a table; try every start in s and check each letter of sub: equal, or an allowed swap

**Complexity.** O(n · m).

<!-- code: allowed_table -->

## The general form

*Pattern matching with flexible letters: try every start, compare with a "may match" rule.*

- 2301 Match Substring After Replacement.
- 28 Find the Index of the First Occurrence in a String.

## Edge cases

- Upper- and lowercase letters and digits.

## Related problems

- 28.
