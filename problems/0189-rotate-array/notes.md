## The task

Rotate an array to the right by `k` steps, in place: the value at index `i` moves to index `(i + k) mod n`. `k` may
be larger than the array.

## Background

**A rotation is a permutation with a simple formula**, `i → (i + k) mod n`. Three facts about it give the three
approaches:

1. **It only depends on `k mod n`.** Rotating by `n` changes nothing, so the first line of every version is
   `k %= n`.
2. **A rotation swaps two blocks.** Write the array as `A B`, where `B` is the last `k` values. The result is `B A`.
   Reversal turns block-swapping into something that can be done in place:
   `reverse(A B) = reverse(B) reverse(A)`, and reversing each part again gives `B A`.
3. **Every permutation is made of cycles.** Following `i → i + k → i + 2k → …` returns to `i`. The number of
   separate cycles is `gcd(n, k)`, each of length `n / gcd(n, k)`. Moving the values along each cycle needs one
   spare variable.

## Approaches

### 1. Three reversals

Reverse the whole array, then reverse the first `k` values, then the rest.

```text
1 2 3 4 5 6 7     k = 3
7 6 5 4 3 2 1     reverse all
5 6 7 4 3 2 1     reverse the first 3
5 6 7 1 2 3 4     reverse the last 4
```

**Complexity.** Time O(n) (each value is swapped at most twice), space O(1).

**Choose it when** asked for the in-place version: short, and hard to get wrong.

<!-- code: three_reversals -->

### 2. Follow the cycles

Start at index 0, carry its value to index `k`, carry the value that was there to `2k`, and so on until the walk
returns to its start. If fewer than `n` values have moved, the array has more than one cycle: start again from the
next index.

**Why counting moves is enough.** The cycles are the residue classes of the indices modulo `gcd(n, k)`, so starting
points `0, 1, 2, …` each open a new cycle until all `n` values have moved. Counting moved values avoids computing
the gcd.

**Complexity.** Time O(n): every value is written once. Space O(1). It does about half the writes of approach 1,
but jumps around the array, so on large arrays it is not faster in practice (cache misses).

**Choose it when** each element may be written only once, or to show the cycle structure of a permutation.

<!-- code: cyclic_replacement -->

### 3. Copy through a second array

Place every value directly at its target index, reading from a copy.

**Complexity.** Time O(n), space O(n).

**Choose it when** memory is no concern; it is the reference version for tests.

> [!NOTE]
> Python: `nums = nums[-k:] + nums[:-k]` would only rebind the local name and leave the caller's list unchanged.
> `nums[:] = ...` writes into the same list. Also, `nums[-0:]` is the whole list, so the code slices with
> `len(nums) - k`.

<!-- code: extra_array -->

## The general form

*Apply a known permutation to an array in place.*

- **Block swap by reversal:** rotate a string (796), rotate a linked list (61, where the list is re-linked
  instead), reverse the words of a sentence in place (151, 186: reverse everything, then each word).
- **Cycle following:** any permutation given by a formula or an index array: apply `nums[i] → nums[perm[i]]` in
  O(1) space, "first missing positive" (41) and other "put each value at its own index" problems.

## Edge cases

- `k = 0`, `k = n`, `k > n`.
- One element.
- `n` and `k` with a common factor: approach 2 needs more than one cycle.

## Related problems

- 61 Rotate List, 151 Reverse Words in a String, 796 Rotate String, 41 First Missing Positive, 48 Rotate Image.
