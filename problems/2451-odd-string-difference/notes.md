## The task

All words have the same length. Turn each word into the list of differences between neighbouring letters. All words share
the same list except one. Return that one.

## Background

**Group by the difference list.** The odd word is the only one in its group.

## Approaches

### 1. Turn each word into its list of differences between neighbouring letters; all but one word share the same list; return the word whose list appears only once

**Complexity.** O(m · n).

<!-- code: difference_keys -->

## The general form

*Find the odd one out: compute a key for each item and count.*

- 2451 Odd String Difference.
- 49 Group Anagrams.

## Edge cases

- The odd word is first.

## Related problems

- 49.
