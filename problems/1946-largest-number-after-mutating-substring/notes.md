## The task

You may pick **one** block of neighbouring digits and replace each digit `x` in it by `change[x]`. Return the
largest number you can get.

## Background

**Start at the first digit that gets bigger.** Earlier digits matter most, so the change should begin at the
first position where `change[x] > x`. Then keep going while digits do not get **smaller** (`change[x] ≥ x`):
equal digits are harmless and let the block reach later gains. Stop at the first digit that would get smaller.

## Approaches

### 1. Start changing at the first digit that gets bigger; keep changing while digits do not get smaller; stop at the first one that would

**Complexity.** O(n).

<!-- code: first_gain_run -->

## The general form

*Largest number from one block change: start at the first gain, extend while there is no loss.*

- 1946 Largest Number After Mutating Substring.
- 1881 Maximum Value after Insertion.

## Edge cases

- No digit gets bigger (unchanged).
- Equal digits inside the block.

## Related problems

- 1881.
