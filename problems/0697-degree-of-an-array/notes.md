## The task

The *degree* of an array is the highest frequency of any value. Return the length of the shortest contiguous
subarray that has the **same degree** as the whole array.

## Background

**Reduce to one value at a time.** A subarray with the full degree `d` must contain some value `x` exactly `d`
times, which is only possible if `x` occurs `d` times in total and the subarray contains **all** its
occurrences. The shortest subarray containing every copy of `x` runs from its first to its last occurrence:

```text
length(x) = last[x] − first[x] + 1
```

The answer is the minimum of this over the values whose count equals the degree.

**Three facts per value** are therefore enough: count, first index, last index: one pass with hash maps, then a
pass over the distinct values.

**In a single pass.** Process the elements left to right; when `x` is seen for the `c`-th time at index `i`,
the span `i − first[x] + 1` covers its first `c` copies. If `c` exceeds the current best degree, the answer is
reset to this span; if it equals it, the answer takes the minimum. When the scan ends, every value with the
final degree has been considered at its last occurrence.

**The pattern** *aggregate per key, then decide among the keys* (a "group by" with several aggregates) is the
same as in SQL: `SELECT min(last − first + 1) … GROUP BY value HAVING count = max`. Recognising a problem as a
group-by avoids sliding-window attempts that do not apply here (the degree is not monotone under shrinking in a
useful way).

## Approaches

### 1. Record count, first index and last index per value; minimise the span among the most frequent values

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: first_last_count -->

### 2. One pass: update the answer whenever a value reaches or raises the current degree

**Complexity.** O(n) time, O(n) space.

**Choose it when** the data arrives as a stream.

<!-- code: single_pass -->

## The general form

*Per-value aggregates (count, first index, last index) from one pass:*

- 697 Degree of an Array (span of the most frequent values).
- 1 Two Sum, 219 Contains Duplicate II (last index of each value).
- 763 Partition Labels (last index of each letter delimits the parts).
- 1624 Largest Substring Between Two Equal Characters (first and last index).
- 169 Majority Element, 347 (counts only).

## Edge cases

- All values distinct (degree 1: answer 1).
- Several values share the degree (the tightest one wins).
- The most frequent value at both ends (the whole array).

## Related problems

- 763 Partition Labels, 1624, 53 Maximum Subarray, 347 Top K Frequent Elements.
