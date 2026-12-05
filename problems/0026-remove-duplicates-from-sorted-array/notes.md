## The task

A sorted array may hold repeated values. Rewrite it in place so that its first `k` places hold each distinct value
once, in the original order, and return `k`. What lies after the first `k` places does not matter. Extra memory must
be O(1).

## Background

**In-place compaction with two pointers.** Many array problems say "remove some elements in place". Deleting from
the middle of an array costs O(n) per deletion, so nobody deletes: instead the kept elements are *copied forward*.

- `read` visits every element once.
- `write` is the length of the result built so far; `nums[0..write-1]` is always a finished, correct prefix.

Because `write ≤ read` at all times, a copy never overwrites a value that has not been read yet. This is what makes
the method safe without a second array.

**What "sorted" buys.** Equal values are neighbours, so "have I kept this value already?" needs no set: compare with
the last value kept.

## Approaches

### 1. Read pointer and write pointer

The first value always stays. From the second value on, copy a value forward only if it differs from the last
value kept (`nums[write - 1]`).

**Why it is correct.** Loop invariant: `nums[0..write-1]` holds the distinct values of `nums[0..read-1]` in order.
A new value differs from all kept values exactly when it differs from the last one, because the array is sorted.

**Complexity.** Time O(n), space O(1).

**Choose it when** asked this question.

<!-- code: read_write -->

### 2. General form: keep at most k copies

Compare the incoming value with the value `k` places back **in the result**. If they are equal, the result already
holds `k` copies (sorted order puts them next to each other), so the incoming one is dropped.

With `k = 1` this is the present problem; with `k = 2` it is problem 80, with no other change.

**Complexity.** Time O(n), space O(1).

**Choose it when** you want one function for the whole family.

<!-- code: keep_at_most_k -->

## The general form

*Keep the elements that pass a test, in place, in order:* one `read` loop, one `write` index, and a test that may
look at the result built so far.

| Problem | Test for keeping `x` |
|---|---|
| 26 Remove Duplicates | `x != nums[write-1]` |
| 80 Remove Duplicates II | `write < 2 or x != nums[write-2]` |
| 27 Remove Element | `x != val` |
| 283 Move Zeroes | `x != 0`, then fill the tail with zeros |
| 1047 / 1209 remove adjacent duplicates in a string | the result prefix is used as a stack |

## Edge cases

- One element.
- All elements equal; all different.
- The returned `k` and the first `k` places are both checked by the judge.

## Related problems

- 27 Remove Element, 80 Remove Duplicates from Sorted Array II, 283 Move Zeroes, 83 Remove Duplicates from Sorted
  List (the same idea on a linked list).
