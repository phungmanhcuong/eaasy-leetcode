## The task

Permute `nums1` to maximise the number of indices `i` with `nums1[i] > nums2[i]`. Return any such permutation.

## Background

The classic story is **Tian Ji's horse race**: you cannot change the opponent's line-up, but you may choose
which of your horses meets which of theirs.

**Greedy 1: decide for their strongest first.** Look at the opponent's values from largest to smallest.

- If **your largest remaining** number beats it, use it: nothing smaller of yours could beat this target, and
  your largest cannot be put to better use (any target it could beat later is smaller).
- If even your largest cannot beat it, the target is **lost whatever you do**: sacrifice your **smallest**
  remaining number, the one least useful elsewhere.

Sorting `nums1` and walking two pointers (`lo`, `hi`) over it implements both moves in O(1) each. The
positions of `nums2` are processed through a sorted **index** array, so the answers land at the right indices.

**Greedy 2: decide for your weakest first.** Sort both. Go through your numbers in increasing order: each
number takes on the **smallest target not yet beaten** if it can beat it; otherwise it can beat nothing still
open (all open targets are at least as large) and becomes a filler for a position that will be lost anyway.

Both yield the same maximum count; the pairing may differ, which is why the tests check the **count of
advantages** (against the optimum computed independently) and that the output is a permutation of `nums1`.

**Strictness.** Equal values do not win (`>`).

**The matching pattern.** *Sort both sides and pair greedily with two pointers*: 455 (assign cookies), 881
(boats), 826 (workers and jobs), 2410 (players and trainers), 948 (bag of tokens).

## Approaches

### 1. Go through nums2 from its largest value: answer with the largest remaining number if it wins, otherwise sacrifice the smallest

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: sort_and_sacrifice_smallest -->

### 2. Go through nums1 in increasing order: each number beats the smallest target still unbeaten, or is set aside as a filler

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** the "smallest sufficient" formulation is more natural.

<!-- code: smallest_winner_for_each -->

## The general form

*Maximum number of winning pairs between two multisets: sort and match greedily.*

- 870 Advantage Shuffle (strictly greater; output the arrangement).
- 455 Assign Cookies, 2410 Maximum Matching of Players With Trainers (at least as large).
- 881 Boats to Save People (pair the lightest with the heaviest).
- 948 Bag of Tokens (two-ended greedy with a resource).
- 2592 Maximize Greatness of an Array (the same problem against a permutation of itself).

## Edge cases

- No number can win (any permutation).
- Every number can win.
- Equal values (not a win).
- Duplicates in either array.

## Related problems

- 455 Assign Cookies, 2592 Maximize Greatness of an Array, 881 Boats to Save People, 948.
