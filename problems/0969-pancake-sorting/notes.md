## The task

A *pancake flip* reverses the prefix `arr[0 … k−1]` for a chosen `k`. Return a sequence of `k` values that
sorts a permutation of `1 … n`. Any sequence of at most `10 · n` flips is accepted.

## Background

**Selection sort with the only available move.** Put the largest value in place, then the second largest, and
so on. To move the value `size` from position `at` to position `size − 1`:

1. flip the prefix of length `at + 1`: the value comes to the **front**;
2. flip the prefix of length `size`: the value goes to the **end** of the unsorted part.

Later flips are shorter and never disturb it. At most 2 flips per value: `2(n − 1) ≤ 10n`.

**Small savings.** Skip both flips if the value is already in place; skip the first if it is already in
front.

**Checking.** The flip sequence is not unique: the tests apply the returned flips to the input and check that
the result is sorted and the length bound holds.

**Not asked: the minimum number of flips.** That is the *pancake number* problem; computing an optimal
sequence is NP-hard, and the best known bounds for the worst case are between `15n/14` and `18n/11`. The
question only asks for a valid sequence, which is why a simple strategy suffices.

**Design lesson.** *Sorting with a restricted operation: find a short macro that puts one element in place
without disturbing those already placed* (here two flips). The same thinking solves 1536-style row swaps, 189
(rotate by three reversals), 31 (next permutation), 2134.

## Approaches

### 1. For each size from n down to 2: flip the maximum to the front, then flip it to its final position

**Complexity.** O(n²) time, at most `2n − 2` flips.

<!-- code: largest_to_the_end -->

## The general form

*Sorting or rearranging with a restricted primitive (prefix reversal, rotation, adjacent swap):*

- 969 Pancake Sorting (prefix reversals).
- 189 Rotate Array (three reversals), 151 Reverse Words in a String.
- 31 Next Permutation (swap + suffix reversal).
- 1536 Minimum Swaps to Arrange a Binary Grid (adjacent row swaps).
- 775 Global and Local Inversions (adjacent swaps and inversions).

## Edge cases

- Already sorted (no flips).
- Reversed input (one flip).
- The largest value already in front or already in place.
- A single element.

## Related problems

- 189 Rotate Array, 31 Next Permutation, 75 Sort Colors.
