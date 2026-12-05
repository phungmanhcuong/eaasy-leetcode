## The task

Pick exactly one non-empty substring and replace each letter in it by the previous letter of the alphabet (`a` becomes `z`).
Return the smallest possible result.

## Background

**Change as early as possible.** The first letter that is not `a` should get smaller; lowering an earlier `a` would turn
it into `z`, which is worse. Then keep lowering the following letters too, but stop before the next `a`.

**All `a`:** the change must still happen. The least damage is turning the very last letter into `z`.

## Approaches

### 1. Find the first letter that is not 'a' and lower every letter of that run by one, stopping at the next 'a'; if the string is all 'a', the operation must still happen, so turn the last letter into 'z'

**Complexity.** O(n).

<!-- code: lower_first_run -->

## The general form

*Smallest string after one change: act at the first position where it helps, as far as it keeps helping.*

- 2734 Lexicographically Smallest String After Substring Operation.
- 1323 Maximum 69 Number.

## Edge cases

- All `a` (the last letter becomes `z`).

## Related problems

- 1323.
