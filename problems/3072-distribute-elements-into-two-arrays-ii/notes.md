## The task

Start `arr1 = [nums[0]]` and `arr2 = [nums[1]]`. Each next number `x` goes to the list with more numbers **bigger than `x`**. On a tie,
to the shorter list; if still tied, to `arr1`. Return `arr1` followed by `arr2`.

## Background

**The slow part is "how many bigger than `x`".** Counting by hand is O(n) each time, too slow for 10⁵ numbers.

**A Fenwick tree per list.** Give each value a rank in sorted order. Each list keeps a Fenwick tree of counts by rank. "How many are at
most `x`" is a prefix sum, so "how many are bigger" is the list size minus that. Inserting is one update.

## Approaches

### 1. Each list needs 'how many of my numbers are bigger than x'; keep one Fenwick tree per list over the sorted values, so each question and each insert is O(log n)

**Complexity.** O(n log n).

<!-- code: two_fenwicks -->

## The general form

*"How many so far are bigger than x?": a Fenwick tree over value ranks.*

- 3072 Distribute Elements Into Two Arrays II.
- 315 Count of Smaller Numbers After Self.

## Edge cases

- All numbers equal.

## Related problems

- 3069, 315.
