## The task

Decide whether an array contains a **132 pattern**: indices `i < j < k` with `nums[i] < nums[k] < nums[j]`
(the first is the smallest, the middle is the largest, the last lies strictly between).

## Background

**Fix the middle.** For a given `j` (the "3"), the best choice for the "1" is the **smallest value to its
left**: a prefix minimum, available in O(1) while scanning. What remains is the search for a "2" to the right
with `min < nums[k] < nums[j]`: scanning for it costs O(n) per `j`, O(n²) overall.

**The O(n) idea: scan from the right and remember the best "2".** Read the array backwards. Maintain

- a **stack** of values that could serve as the "3", and
- `two`: the **largest value seen so far (to the right) that has a larger value somewhere to its left** (a
  value that can be a "2" with a known "3").

For each new element `x` (moving left):

```text
if x < two:                      x is a "1": pattern found
while stack top < x:   two = pop     x is a "3" for those smaller values; they become candidate "2"s
push x
```

**Why popped values only get larger.** The stack holds values in decreasing order from bottom to top: the smallest is
on top. A value is popped only by something larger arriving on its left, which is exactly the "3 before 2"
relation. Because the stack is monotonic, successive pops produce increasing values, and across the whole scan
`two` never decreases (anything pushed later is larger than the previous `two`, or the function would have
returned). So `two` is always the best available "2", and "is the current element smaller than it?" is the only
test needed for a "1".

**Strictness.** All three inequalities are strict: popping uses `<` (an equal value is not a "3" for it), and
the test uses `<`.

This is the canonical example of a monotonic stack solving a **three-element pattern** by scanning in the
direction that fixes the two "later" elements first.

## Approaches

### 1. Scan from the right with a decreasing stack, keeping the best candidate for the '2'

**Complexity.** Each element is pushed and popped at most once: O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: stack_from_right -->

### 2. For each j: the smallest value before it, then look for a k after it in between

**Complexity.** O(n²): too slow for n = 2·10⁵ (marked slow); the derivation step and the reference for the
tests.

<!-- code: prefix_min_scan -->

## The general form

See the fixed-pattern list in [problem 334](../0334-increasing-triplet-subsequence/README.md). Monotonic stacks
answer "nearest larger / smaller" questions, and with one extra variable, patterns over three positions:

- 456 132 Pattern.
- 496 / 503 / 739 Next Greater Element, Daily Temperatures (the basic use).
- 84 Largest Rectangle in Histogram, 42 Trapping Rain Water (nearest smaller on both sides).
- 907 Sum of Subarray Minimums, 2104 (count subarrays by their minimum).
- 1130, 2866 (build optimal structures with a decreasing stack).

## Edge cases

- Fewer than three elements.
- Equal values (never part of a strict pattern with each other).
- A pattern whose "1" is not the global minimum.
- Monotone arrays (no pattern).

## Related problems

- 334 Increasing Triplet Subsequence, 496 Next Greater Element I, 739 Daily Temperatures, 84.
