## The task

You may reverse any piece of `arr` as often as you like. Can you make it equal to `target`?

## Background

**Reversing a piece of length 2 swaps two neighbours.** With neighbour swaps you can sort any array (that is
how bubble sort works). So you can turn `arr` into any order of its own numbers.

That means the answer is yes exactly when both arrays hold the **same numbers, the same number of times**.
Count them and compare.

## Approaches

### 1. Reversing pieces can sort any array, so the arrays can be made equal exactly when they hold the same numbers with the same counts

**Complexity.** O(n).

<!-- code: compare_counts -->

## The general form

*"Can one be rearranged into the other?": compare counts.*

- 1460 Make Two Arrays Equal by Reversing Subarrays.
- 242 Valid Anagram.

## Edge cases

- One element.
- The same numbers but different counts.

## Related problems

- 242.
