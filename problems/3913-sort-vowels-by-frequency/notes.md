## The task

Rearrange only the vowels so the most frequent vowel comes first, then the next, and so on (ties: the vowel that appears first in `s` goes first).
Other letters stay in place.

## Background

**Count, order, refill.** Count each vowel and note its first position. Sort the five vowels by (count, high first; then first position). Then walk
through the string and fill the vowel positions from that sorted sequence.

## Approaches

### 1. Count each vowel and note where it first appears; order the vowels by count (high first), then by first appearance; write them back into the vowel positions in that order, each repeated as often as it appears

**Complexity.** O(n).

<!-- code: refill_vowel_slots -->

## The general form

*Reorder only some positions: collect them, sort, and write back in place.*

- 3913 Sort Vowels by Frequency.
- 2785 Sort Vowels in a String.

## Edge cases

- No vowels (unchanged).

## Related problems

- 2785, 451.
