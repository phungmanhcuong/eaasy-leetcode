## The task

Change as few letters as possible to make `s` a palindrome. Among all ways with that fewest number of changes, return the
alphabetically smallest result.

## Background

**Look at pairs from both ends.** The two letters of each pair must end up equal. If they differ, one change is needed, and
it should turn the larger letter into the smaller one, which also makes the result as small as possible.

## Approaches

### 1. Compare the letters at both ends moving inwards; when they differ, change the larger one to the smaller one (one change per pair, and the smallest result)

**Complexity.** O(n).

<!-- code: smaller_of_pair -->

## The general form

*Make a palindrome: fix each pair from both ends.*

- 2697 Lexicographically Smallest Palindrome.
- 125 Valid Palindrome.

## Edge cases

- Already a palindrome.

## Related problems

- 125.
