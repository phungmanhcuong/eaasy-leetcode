## The task

An array of length `n` holds integers from 1 to `n` (some repeated, so some missing). Return all values in
`1 … n` that do not appear. The follow-up: O(n) time and no extra space (the output does not count).

## Background

The twin of [problem 442](../0442-find-all-duplicates-in-an-array/README.md): the same input, read from the
other side. There, a value that finds its cell already marked is a duplicate; here, a **cell that nobody
marked** names a missing value.

**The array as its own hash table.** Value `v` owns cell `v − 1`. Pass 1: for every value, make its cell
negative (if it is not already). Pass 2: every cell that is still positive belongs to a value that never
occurred. Reading always goes through `abs`, because a cell may have been negated by an earlier value.

**Why `if nums[v−1] > 0` before negating.** A value can occur several times here (not only twice as in 442);
negating unconditionally would flip the sign back on the second occurrence and erase the mark.

The second pass can restore the signs, leaving the input as it was.

**With extra memory** the problem is trivial: a set of the values, then list the absentees. Stating it first and
then removing the memory with the index trick is the expected progression.

## Approaches

### 1. Negate the cell that each value points to; cells left positive name the missing values

**Complexity.** O(n) time, O(1) extra space.

**Choose it when** the follow-up is asked.

<!-- code: sign_marking -->

### 2. Put the values in a set and list what is absent from 1..n

**Complexity.** O(n) time and space.

**Choose it when** modifying the input is not allowed.

<!-- code: hash_set -->

## The general form

See the table in [problem 442](../0442-find-all-duplicates-in-an-array/README.md): values confined to the index
range let each value mark its own cell (41, 268, 287, 442, 448, 645).

## Edge cases

- Nothing missing (a permutation).
- One value filling the whole array.
- The value `n` or the value 1 missing.
- Values occurring more than twice.

## Related problems

- 442 Find All Duplicates in an Array, 41 First Missing Positive, 268 Missing Number, 645 Set Mismatch.
