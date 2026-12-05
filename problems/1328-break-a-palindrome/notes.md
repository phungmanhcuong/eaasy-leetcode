## The task

Change **exactly one** letter of a palindrome so that it is **no longer** a palindrome and is as small as
possible in alphabetical order. Return `""` if that cannot be done.

## Background

**Make it smaller as early as possible.** The smallest result comes from changing the earliest letter we
can into `a`. Only letters in the **first half** count: changing the middle letter of an odd-length
palindrome leaves it a palindrome.

- If some letter in the first half is not `a`, change the first one into `a`.
- If the first half is all `a`, any lowering is impossible; the next best is to make the **last** letter as
  small as possible while still different: change it to `b`.

**A single letter** is always a palindrome after any change: return `""`.

**Related:** 1323 (largest number with one change), 125 (valid palindrome).

## Approaches

### 1. Change the first letter in the first half that is not 'a' into 'a'; if all are 'a', change the last letter into 'b'

**Complexity.** O(n).

<!-- code: first_half_change -->

## The general form

*Smallest string after one change: make the earliest possible position smaller.*

- 1328 Break a Palindrome.
- 1323 Maximum 69 Number.
- 1663 Smallest String With A Given Numeric Value.

## Edge cases

- One letter (`""`).
- All `a`.
- Only the middle letter is not `a` (`aba` → `abb`).

## Related problems

- 1323, 1663.
