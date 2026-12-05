## The task

Return the third largest **distinct** value of an array; if there are fewer than three distinct values, return
the maximum. The follow-up asks for O(n).

## Background

**Top-k with k variables.** For a small fixed `k`, keep the `k` best values in named variables and shift them
down when a new value enters: one pass, constant memory. (For general `k` this becomes a heap of size `k`,
problem 215.)

Two details make this "easy" problem a common source of wrong answers:

**1. Distinct.** A value equal to one of the three kept values must be **skipped**, not inserted again
(`[2, 2, 3, 1]`: the third maximum is 1, not 2). Skipping duplicates of the current top three is enough:
anything else that repeats is too small to matter.

**2. "Not found yet" is not a number.** The natural sentinel, the smallest 32-bit integer, is a **legal
input**: with `[−2³¹, 1, 2]` the third maximum really is −2³¹, and a solution that uses that value to mean
"empty" returns the maximum instead. Use a separate representation for "no value": `null` / `None`, a `long`
sentinel below the int range, or a counter of distinct values seen.

**The simple version.** Put the values in a set to deduplicate, sort, take the third from the top:
O(n log n). An ordered set capped at three elements gives O(n) with the same clarity.

## Approaches

### 1. Track the three largest distinct values in one pass

**Complexity.** O(n) time, O(1) space.

**Choose it when** the follow-up is asked.

<!-- code: three_variables -->

### 2. Sort the distinct values

**Complexity.** O(n log n) for the Python version; the Java version keeps an ordered set of at most three
values: O(n).

**Choose it when** clarity matters more than the constant.

<!-- code: sorted_distinct -->

## The general form

*The k largest (or k-th largest) values:*

| k | Tool |
|---|---|
| 1 or 2 (53-style running best, 1464 Maximum Product of Two Elements) | one or two variables |
| 3 (414, 628 Maximum Product of Three Numbers) | three variables |
| general k (215, 703, 347) | heap of size k, or quickselect |
| all of them in order | sort |

## Edge cases

- Fewer than three distinct values.
- Duplicates of the largest values.
- The smallest 32-bit integer as an element.
- A single element.

## Related problems

- 215 Kth Largest Element in an Array, 628 Maximum Product of Three Numbers, 703 Kth Largest Element in a
  Stream, 1464.
