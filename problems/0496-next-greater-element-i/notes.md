## The task

`nums2` has distinct values and `nums1` is a subset of it. For every value of `nums1`, find its **next greater
element** in `nums2`: the first value to its right that is larger, or −1.

## Background

**The monotonic stack computes the next greater element of every position in one pass.** Scan `nums2` left to
right, keeping a stack of values that have **not yet found** a greater value to their right.

```text
for each x:
    while the stack's top is smaller than x:   pop it; its next greater element is x
    push x
```

- The stack is always **decreasing** from bottom to top: a value is pushed only after everything smaller has
  been popped.
- Therefore, when `x` arrives, the elements it resolves are exactly those on top that are smaller, and they are
  popped in one go.
- Whatever remains at the end has no greater element to its right.

Each value is pushed once and popped at most once: **O(n) in total**, although an individual step may pop many
elements (amortised analysis).

**Answering the queries.** Values are distinct, so a hash map *value → next greater value* built during the scan
answers each element of `nums1` in O(1).

**Why it works, in one sentence:** an element that is smaller than a later element can never be the answer for
anything further left once that later element has been seen, so it can be discarded; what survives is a
decreasing sequence of "still open" candidates.

This is the entry problem for the pattern. Variations change the direction of the scan, strict versus
non-strict comparison, and what is stored (values, indices, distances).

## Approaches

### 1. One pass over nums2 with a decreasing stack; a map from value to its next greater value

**Complexity.** O(m + n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: monotonic_stack_map -->

### 2. For each query, find it in nums2 and scan to the right

**Complexity.** O(m·n); fine for 1000 elements.

**Choose it when** stating the problem's definition before optimising.

<!-- code: brute_force -->

## The general form

*Nearest greater / smaller element with a monotonic stack:*

| Problem | Looks for | Stack holds |
|---|---|---|
| 496 Next Greater Element I | next greater value | values |
| 503 Next Greater Element II | the same on a circular array | indices, two passes |
| 739 Daily Temperatures | distance to the next warmer day | indices |
| 901 Online Stock Span | previous greater, with spans | (price, span) pairs |
| 84 Largest Rectangle in Histogram | nearest smaller on both sides | indices of increasing bars |
| 1019 Next Greater Node In Linked List | next greater in a list | (index, value) |
| 456 132 Pattern, 402 Remove K Digits | patterns and greedy subsequences | values |

## Edge cases

- A decreasing array (all −1).
- The last element (always −1).
- One element resolving several earlier ones at once.

## Related problems

- 503 Next Greater Element II, 739 Daily Temperatures, 556 Next Greater Element III, 84.
