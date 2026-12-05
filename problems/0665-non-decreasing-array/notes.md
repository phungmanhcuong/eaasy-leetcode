## The task

Decide whether an array can be made non-decreasing by **changing at most one element** (to any value).

## Background

**Counting descents is not enough.** A descent is a position with `a[i − 1] > a[i]`. Two descents certainly
need two changes. But a single descent is not always repairable: `[3, 4, 2, 3]` has one descent (4 > 2) and no
single change fixes it, because 2 is also below 3 and the last 3 is below 4.

**How to repair one descent `a[i − 1] > a[i]`.** One of the two elements must change, and there are two
candidates:

- **lower `a[i − 1]` to `a[i]`**: preferred, because making a value smaller never harms anything to its right.
  It is allowed when the element before it permits: `i < 2` or `a[i − 2] ≤ a[i]`;
- otherwise **raise `a[i]` to `a[i − 1]`**: forced when `a[i]` is smaller than `a[i − 2]` too. This may create a
  new descent further right, which the continuing scan will detect.

After the repair, continue scanning; a second descent means failure. The greedy choice is safe because the
first option changes nothing that later comparisons use, and the second is the only one left.

**The "try both" formulation** avoids the case analysis: at the first descent, build both repaired arrays and
test whether either is sorted. If neither is, no single change works (any fix must touch one of these two
elements, and the best value for each is the neighbour's).

**Pattern.** "At most one modification allowed" problems (680 valid palindrome with one deletion, 1909) share
the plan: scan until the first violation, then branch on the constant number of ways to spend the allowance.

## Approaches

### 1. At the first descent, lower the left element if possible, otherwise raise the right one; a second descent fails

**Complexity.** O(n) time, O(1) space if the input may be modified.

**Choose it when** asked this question.

<!-- code: greedy_repair -->

### 2. Find the first descent and test both ways of repairing it

**Complexity.** O(n) time, O(n) space for the copies.

**Choose it when** you prefer an argument with no special cases.

<!-- code: try_both_repairs -->

## The general form

*One violation may be forgiven: locate the first violation, then try each way to spend the allowance.*

- 665 Non-decreasing Array (change one element).
- 680 Valid Palindrome II (delete one character: skip left or skip right).
- 1909 Remove One Element to Make the Array Strictly Increasing.
- 161 One Edit Distance.
- 2972 / 1574 (remove one subarray: prefix and suffix that are already sorted).

## Edge cases

- One or two elements (always possible).
- A descent at the very start or the very end.
- One descent that cannot be repaired (`[3, 4, 2, 3]`).
- Equal neighbours (allowed).

## Related problems

- 680 Valid Palindrome II, 1909, 2289 Steps to Make Array Non-decreasing, 300.
