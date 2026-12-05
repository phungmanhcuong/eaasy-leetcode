## The task

For every element of a **circular** array, return the next greater number: the first larger value met when
walking forward, wrapping around from the end to the beginning; −1 if none exists.

## Background

[Problem 496](../0496-next-greater-element-i/README.md) on a ring, with two changes.

**1. A circular array is handled by going around twice.** Conceptually append a copy of the array to itself:
every element then has the whole ring to its right. No copy is needed; iterate `k` from 0 to `2n − 1` and use
the index `k mod n`. After two laps every element has been compared with all the others.

**2. The stack holds indices, not values.** Values may repeat here, so a map keyed by value (as in problem 496)
would be ambiguous. Store the **index** of each waiting element and write the answer directly into the result
array at that index.

```text
for k in 0 … 2n − 1:      i = k mod n
    while the stack's top index holds a value smaller than nums[i]:   pop it; its answer is nums[i]
    push i   (only during the first lap)
```

Pushing in the second lap is unnecessary: every index is already on the stack or resolved, and pushing again
would only create duplicates. Elements still on the stack at the end are copies of the maximum: their answer
stays −1.

**Strict comparison.** "Greater" is strict: an equal value does not resolve a waiting element, so the pop
condition is `<`.

**The doubling trick** applies to many circular problems: circular subarrays (918 by a different argument),
circular string matching (`s + s`, problems 459 and 796), and ring buffers.

## Approaches

### 1. Monotonic stack of indices, walking the array twice

**Complexity.** Each index is pushed and popped at most once: O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: stack_two_passes -->

### 2. For each index scan up to n - 1 following positions circularly

**Complexity.** O(n²): 10⁸ steps at the limit (marked slow). The definition, and the reference for the tests.

<!-- code: brute_force -->

## The general form

See the monotonic-stack table in [problem 496](../0496-next-greater-element-i/README.md). Circular variants by
doubling:

- 503 Next Greater Element II.
- 2134 Minimum Swaps to Group All 1's Together II (a window sliding over the doubled array).
- 1004-style windows on rings, 213 House Robber II (split into two linear cases instead).
- 918 Maximum Sum Circular Subarray (total minus the minimum subarray).

## Edge cases

- All elements equal (all −1).
- The maximum occurring several times (each copy gets −1).
- A strictly decreasing array (everything wraps around to the first element).
- A single element.

## Related problems

- 496 Next Greater Element I, 739 Daily Temperatures, 556 Next Greater Element III, 918.
