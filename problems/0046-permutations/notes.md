## The task

Return every ordering of a list of distinct integers, in any order.

## Background

**Permutations as a decision tree.** Position 0 can take any of the `n` values, position 1 any of the remaining
`n − 1`, and so on: `n!` leaves. (1, 2, 6, 24, 120, 720 for n = 1…6; the limit here is n = 6.)

The backtracking template of problem 17 applies, with one new requirement: *the choices at a level depend on what
was chosen above*. Something must record which values are still free. The three approaches differ only in that
record:

| Record of "still free" | Idea |
|---|---|
| a boolean per element | mark on the way down, unmark on the way up |
| the array itself | the free values are `nums[pos..]`; choosing = swapping one of them to `pos` |
| none | walk the arrangements in dictionary order with the next-permutation step |

Whatever the method, **each result must be copied** when it is recorded: the buffer keeps changing afterwards.
Forgetting the copy yields `n!` references to one list.

## Approaches

### 1. Backtracking with a used[] array

**Complexity.** `n!` leaves, each copied in O(n); the inner nodes add a constant factor: O(n · n!). Extra space
O(n).

**Choose it when** asked this question: the clearest, and the one that extends to duplicates (47) with one extra
condition. It lists the results in dictionary order of positions.

<!-- code: backtracking_used -->

### 2. Backtracking by swapping in place

`nums[0..pos−1]` is the fixed prefix. For each `i ≥ pos`, swap `nums[i]` into position `pos`, recurse, swap back.

**Complexity.** The same; no `used` array and no second buffer.

**Choose it when** memory or speed matters. The results do not come out in dictionary order, and handling
duplicates needs a per-level set instead of a simple neighbour test.

<!-- code: swap_in_place -->

### 3. Sort, then step with next-permutation

Start from the sorted arrangement and apply the step of problem 31 until it reports the end.

**Complexity.** The step is O(n) in the worst case and O(1) on average: O(n · n!) with the copies. No recursion. Extra space is O(n): Python's slice reversal makes a temporary copy, and the first sort needs a little memory too.

**Choose it when** arrangements are wanted one at a time (an iterator), in dictionary order, or when the input
may have duplicates: this version handles them without any change.

<!-- code: next_permutation -->

## The general form

*Arrange items, each used once:* a decision per position, with a record of what is still available.

- 47 Permutations II: duplicates, one skip rule more.
- 60 Permutation Sequence: the k-th arrangement directly, by factorials.
- 784 Letter Case Permutation: two choices per letter (not a permutation in the strict sense).
- 51 N-Queens, 526 Beautiful Arrangement: permutations with a validity test that prunes.
- 996 Number of Squareful Arrays: permutations of a multiset with an adjacency condition.

## Edge cases

- One element.
- Input not sorted (approach 3 sorts first).
- The count must be exactly `n!`.

## Related problems

- 31 Next Permutation, 47 Permutations II, 77 Combinations, 78 Subsets, 60 Permutation Sequence.
