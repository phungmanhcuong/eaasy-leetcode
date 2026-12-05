## The task

For each day, return the number of days until a **strictly warmer** temperature occurs, or 0 if there is none.

## Background

The **next greater element** problem (496) asking for the *distance* instead of the value: the showcase of the
monotonic stack.

**The stack holds unanswered days.** Scan left to right. The stack contains the indices of days that have not
yet seen a warmer day; their temperatures are **non-increasing** from bottom to top (if a later day were
warmer than an earlier one on the stack, the earlier would already have been answered).

When day `i` arrives:

```text
while the top day is colder than day i:   pop it;  answer[top] = i − top
push i
```

Day `i` is the *first* warmer day for everything it pops, because any warmer day in between would have popped
them earlier. Days never popped have no warmer day: their answer stays 0.

**Amortised O(n).** Each index is pushed once and popped at most once, so the inner `while` loop executes at
most `n` times in total, however it is distributed over the outer iterations.

**Store indices, not temperatures.** The distance needs positions; the temperature is available through the
index.

**Strictly warmer.** Equal temperatures do not pop (`<`, not `≤`): an equal day is not an answer.

**The right-to-left alternative without a stack.** Compute answers from the last day backwards. For day `i`,
start at `j = i + 1`; if day `j` is not warmer, the next candidate is **the first day warmer than `j`**, which
is `j + res[j]` (already known); if `res[j]` is 0, nothing warmer exists. The `res` array itself is the chain
of "next warmer" pointers. Also O(n) amortised.

## Approaches

### 1. Stack of days still waiting for a warmer day; a warmer day resolves them

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: monotonic_stack -->

### 2. Fill the answers from the right, jumping along the answers already known

**Complexity.** O(n) time, O(1) extra space.

**Choose it when** the follow-up asks to drop the stack.

<!-- code: jump_from_the_right -->

## The general form

See the monotonic-stack table in [problem 496](../0496-next-greater-element-i/README.md).

| Problem | For each element |
|---|---|
| 739 Daily Temperatures | distance to the next greater |
| 496 / 503 Next Greater Element I / II | value of the next greater (II: circular) |
| 901 Online Stock Span | distance to the previous greater (online) |
| 84 Largest Rectangle in Histogram | previous and next smaller |
| 42 Trapping Rain Water | bounded by greater bars on both sides |
| 1475 Final Prices With a Special Discount | next smaller or equal |

## Edge cases

- Decreasing or constant temperatures (all zeros).
- Equal temperatures (not warmer).
- A long wait across many colder days.
- A single day.

## Related problems

- 496 Next Greater Element I, 503 Next Greater Element II, 901 Online Stock Span, 84.
