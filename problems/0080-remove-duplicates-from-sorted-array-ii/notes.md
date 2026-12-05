## The task

A sorted array may hold repeated values. Rewrite it in place so that each value appears **at most twice**, in the
original order, and return the new length `k`. Extra memory must be O(1).

## Background

This is the `k = 2` case of the family introduced in
[problem 26](../0026-remove-duplicates-from-sorted-array/README.md) (in-place compaction with a read pointer and
a write pointer). The test that decides whether to keep the incoming value `x`:

```text
keep x   <=>   write < 2   or   nums[write - 2] != x
```

**Why two places back, and in the result.** The result prefix is sorted. If the value two places back in the
*result* equals `x`, then the last two kept values are both `x` (sorted order puts them together), so `x` would
be a third copy. If it differs, at most one copy of `x` has been kept.

**The classic mistake** is to compare with the **input** two positions back (`nums[read − 2]`). The input cells
before `read` may already have been overwritten by the compaction, and even when they have not, the test "the
input two back equals x" drops the third copy but then also the fourth is compared with the second… it happens to
work in some arrangements and fails in others. The result prefix is the only region with a clean invariant.

## Approaches

### 1. Compare with the value two places back in the result

**Complexity.** Time O(n), space O(1). Replacing 2 by any `k` gives "at most k copies".

**Choose it when** asked this question.

<!-- code: read_write_k -->

### 2. Count the length of each run

Track how long the current run of equal values is; keep a value while its run length is at most 2.

**Complexity.** Time O(n), space O(1).

**Choose it when** you want the direct translation of the statement. Take care to compare with the *input's*
previous value before it can be overwritten: the Java version reads `nums[read − 1]`, which is safe only because
`write ≤ read` means that cell either was not overwritten or was overwritten with the same value; the Python
version keeps the previous value in a variable to make that explicit.

<!-- code: count_runs -->

## The general form

See the table in problem 26: *keep the elements that pass a test, in place, in order*, where the test may look
at the result built so far.

## Edge cases

- Fewer than three elements (nothing can be removed).
- Runs of length exactly 2, exactly 3, and much longer.
- A long run at the very end.

## Related problems

- 26 Remove Duplicates from Sorted Array, 27 Remove Element, 82 / 83 Remove Duplicates from Sorted List,
  283 Move Zeroes.
