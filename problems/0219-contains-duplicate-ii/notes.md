## The task

Decide whether an array has two **different** indices `i` and `j` with `nums[i] == nums[j]` and `|i − j| ≤ k`.

## Background

Problem 217 with a distance condition. Two views, each a pattern.

**"Where did I last see this value?"** For the current index, the only earlier copy worth checking is the
**nearest** one, i.e. the latest occurrence: if that one is too far, all older copies are further still. So a
map `value → latest index` suffices, and it must be **updated every time**, also when the test fails. Storing
only the first occurrence misses pairs such as the 2nd and 3rd copy.

This "keep the most recent position of each key" map is the one used for the sliding window of problem 3 and
for many "nearest previous equal element" questions.

**"Is this value among the last k?"** Equivalently, look at a **window** of the last `k` elements and ask
whether the new value is already in it. Keep the window's values in a set: add the new element, remove the one
that falls out. The set never grows beyond `k` entries, which matters when `k` is small and the array is huge
(or a stream).

Because the window never contains a repeat (the function would have returned), a set is enough; no counts are
needed.

**The boundary.** The condition is `≤ k`: indices exactly `k` apart qualify. With `k = 0` no two different
indices qualify.

## Approaches

### 1. Map from each value to its latest index

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: last_index_map -->

### 2. A set holding the last k values

**Complexity.** O(n) time, O(min(n, k)) space.

**Choose it when** memory matters or the input is a stream; it is the base for problem 220, where the window is
searched for *near* values.

<!-- code: sliding_set -->

## The general form

See the table in [problem 217](../0217-contains-duplicate/README.md). The fixed-size sliding window that
maintains a data structure of its contents:

- 219 (a set), 220 (buckets or an ordered set), 239 Sliding Window Maximum (a monotonic deque), 480 Sliding
  Window Median (two heaps), 567 / 438 (letter counts), 187 (a rolling code).

## Edge cases

- `k = 0`.
- Copies exactly `k` apart and `k + 1` apart.
- Three or more copies where only later pairs are close.
- `k` larger than the array.

## Related problems

- 217 Contains Duplicate, 220 Contains Duplicate III, 3 Longest Substring Without Repeating Characters,
  239 Sliding Window Maximum.
