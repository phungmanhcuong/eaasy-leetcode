## The task

Remove exactly one copy of `digit` from the number string so that the result is as large as possible.

## Background

**Try each copy.** The string has at most 100 characters. All results have the same length, so comparing them as text
gives the same order as comparing them as numbers.

(Greedy alternative: remove the first copy whose next digit is larger; otherwise remove the last copy.)

## Approaches

### 1. Try removing each copy of the digit and keep the largest result (all results have the same length, so comparing them as strings works)

**Complexity.** O(n²).

<!-- code: try_each -->

## The general form

*Remove one item to maximise: try each, or use the "next is bigger" greedy.*

- 2259 Remove Digit From Number to Maximize Result.
- 402 Remove K Digits.

## Edge cases

- The digit appears once.

## Related problems

- 402.
