## The task

Rearrange a string of lowercase letters and digits so that no two letters and no two digits are next to each
other. Return any such arrangement, or `""` if none exists.

## Background

**Alternate the two groups.** Letters and digits must take turns. That works only if their counts differ
by at most 1; then start with the larger group.

**Checking.** Many arrangements are correct: the tests check that the answer uses the same characters and
alternates.

## Approaches

### 1. Split into letters and digits; if their counts differ by more than 1, impossible; otherwise alternate, starting with the larger group

**Complexity.** O(n).

<!-- code: alternate_groups -->

## The general form

*Interleave two groups: possible only when their sizes differ by at most 1.*

- 1417 Reformat The String.
- 922 Sort Array By Parity II.
- 767 Reorganize String.

## Edge cases

- Only letters or only digits (impossible unless length 1).
- One more of either kind.

## Related problems

- 922, 767.
