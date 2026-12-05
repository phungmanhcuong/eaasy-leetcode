## The task

Return the maximum sum of a **non-empty** subarray from which **at most one** element may be deleted (the
subarray must remain non-empty after the deletion).

## Background

**Kadane's algorithm with one more state.** For the plain maximum subarray (53), one value per position
suffices: the best sum of a subarray **ending here**. With an optional deletion, track two:

```text
keep    = best sum ending at i with no deletion
deleted = best sum ending at i with exactly one deletion

deleted = max(deleted + x,  keep_before)        the deletion was earlier  |  x itself is deleted
keep    = max(keep + x,  x)
```

`deleted` uses the old `keep`: update it first. Initially `deleted = −∞` (a subarray of one element cannot
lose it).

**Non-emptiness.** "Delete `x` itself" yields `keep_before`, the best subarray ending just before `x`,
which is non-empty. So `deleted` never represents an empty selection, and an all-negative array correctly
returns its largest element.

**Second view: join a left part and a right part.** Let `endingAt[i]` and `startingAt[i]` be the best
subarray sums ending / starting exactly at `i`. Deleting position `i` and using both sides gives
`endingAt[i − 1] + startingAt[i + 1]`. Take the best over all `i`, and over "no deletion". Two passes, O(n)
memory: often the easier one to derive.

**States as "how many special actions have been used"** is the common extension of a one-pass DP: 123 /
188 (stock with k transactions), 487 (flip at most one zero), 1493, 2321, 1746 (maximum subarray after one
squaring operation).

## Approaches

### 1. Kadane with two states: best subarray ending here with no deletion, and with exactly one deletion

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: two_state_kadane -->

### 2. Best subarray ending at i and best starting at i; deleting position i joins the two neighbours

**Complexity.** O(n) time, O(n) space.

**Choose it when** the prefix / suffix argument is easier to explain.

<!-- code: best_ending_and_starting -->

## The general form

*Maximum subarray with one allowed modification: add a state for "modification already used".*

- 1186 Maximum Subarray Sum with One Deletion.
- 53 Maximum Subarray (no modification).
- 1746 Maximum Subarray Sum After One Operation (square one element).
- 1493 Longest Subarray of 1's After Deleting One Element.
- 918 Maximum Sum Circular Subarray.

## Edge cases

- A single element (it cannot be deleted).
- All elements negative (the largest one).
- All positive (no deletion).
- Two adjacent negatives between positive parts (only one can be bridged).

## Related problems

- 53 Maximum Subarray, 1746, 1493, 918.
