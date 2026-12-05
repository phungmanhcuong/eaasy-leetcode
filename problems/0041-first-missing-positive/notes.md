## The task

Return the smallest positive integer that does not occur in an unsorted array. Required: O(n) time and O(1) extra
memory.

## Background

**The answer lies in 1 … n + 1.** With `n` cells the array can hold at most the values 1 … n; if it holds all of
them the answer is `n + 1`, otherwise it is the smallest one missing. Values ≤ 0 and values > n can be ignored.
This *pigeonhole bound* turns an unbounded question into one about `n` yes/no facts: "is `v` present?" for
`v = 1 … n`.

**The array is its own hash table.** `n` facts need `n` bits of storage, and the input array has `n` cells. Since
the interesting values are exactly the valid indices (shifted by one), the cell at index `v − 1` can carry the
fact about `v`. Two ways to store it:

- **Cyclic sort:** physically move value `v` to index `v − 1`. Afterwards the first index `i` whose cell is not
  `i + 1` gives the answer.
- **Sign marking:** leave the values where they are and flip the *sign* of the cell at index `v − 1`. The
  magnitude still holds the original value, the sign holds the flag.

Both rest on the same permission: the input may be modified. If it may not be, O(1) extra memory is impossible
here.

## Approaches

### 1. Put each value v at index v − 1

For each index, swap its value to its home until the cell holds a value that is out of range or already at home.

**Why it is O(n).** Every swap puts one value at its final place, and a value at its place is never moved again:
at most `n` swaps in total, however the `while` loops are distributed.

**The duplicate trap.** The loop condition must compare the **target cell** with the value
(`nums[nums[i] − 1] != nums[i]`), not the index with the value. With `[1, 1]` the second 1 is not at home, its
home already holds a 1, and a condition "`nums[i] != i + 1`" would swap for ever.

**Complexity.** Time O(n), space O(1).

**Choose it when** asked this question; the result (array as "value at its index") is also easy to inspect.

<!-- code: cyclic_sort -->

### 2. Mark presence with the sign of the cell

First make every cell positive by replacing irrelevant values with `n + 1`. Then for each value `v ≤ n` (read
through `abs`, because the cell may already be marked) make cell `v − 1` negative. Cells left positive name the
missing values.

**Complexity.** Three passes: O(n) time, O(1) space.

**Choose it when** swapping is awkward, or for the related "find duplicates / find all missing" problems, where
it is the shortest solution.

> [!NOTE]
> Step 1 also removes the smallest `int`, whose absolute value does not exist in 32 bits.

<!-- code: sign_marking -->

### 3. Hash set of the values

**Complexity.** O(n) time, O(n) space: it breaks the memory requirement but is the reference version.

<!-- code: hash_set -->

## The general form

*An array of n values drawn from 1 … n (or 0 … n): use index ↔ value as a perfect hash.*

| Problem | Read off after placing / marking |
|---|---|
| 41 First Missing Positive | first index without its value |
| 268 Missing Number | the same (or sum / XOR) |
| 448 Find All Numbers Disappeared in an Array | all such indices |
| 442 Find All Duplicates, 287 Find the Duplicate Number | a cell that is marked twice |
| 645 Set Mismatch | the duplicate and the missing one together |

## Edge cases

- 1 is missing (answer 1), including arrays of only negative or only huge values.
- The array is exactly 1 … n (answer n + 1).
- Duplicates.
- Extreme integers.

## Related problems

- 268 Missing Number, 448, 442, 287 Find the Duplicate Number, 645 Set Mismatch.
