## The task

Rearrange the characters of a string in **decreasing order of frequency**: equal characters must stay together,
and characters with the same frequency may come in any order.

## Background

Two steps, as in problem 347: **count**, then **order the distinct characters by their count**.

**Do not sort the string's characters with a frequency comparator.** That sorts `n` items (O(n log n)) and, with
a comparator that looks only at the frequency, lets different characters of equal frequency interleave
(`"abab"` for counts 2 and 2), which violates "equal characters together". Sort the **distinct characters**
(at most 62 here) and then write each one `count` times: grouping is automatic.

**Bucket sort on the counts.** A frequency is an integer between 1 and `n`, so the characters can be dropped
into buckets indexed by frequency and read from the highest bucket down: O(n), no comparisons. This is the
technique of problem 347 producing the full order instead of the top `k`.

With a small alphabet the difference between O(u log u) for sorting the distinct characters and the bucket pass
is negligible; the point is to recognise *"sort by a key that is a small non-negative integer"* as a bucket
(counting) sort.

**Details.** Upper and lower case are different characters; digits occur too. Build the result with a string
builder or a list of pieces.

## Approaches

### 1. Count, bucket the characters by frequency, write from the fullest bucket down

**Complexity.** O(n) time and space.

**Choose it when** asked for linear time.

<!-- code: bucket_by_frequency -->

### 2. Count, then sort the distinct characters by count

**Complexity.** O(n + u log u) for `u` distinct characters.

**Choose it when** asked this question: the shortest correct solution.

<!-- code: sort_by_count -->

## The general form

See [problem 347](../0347-top-k-frequent-elements/README.md): *order or select by frequency.*

- 451 Sort Characters By Frequency (all, grouped).
- 347 Top K Frequent Elements, 692 Top K Frequent Words (the top k).
- 1636 Sort Array by Increasing Frequency (ties broken by value).
- 767 Reorganize String, 621 Task Scheduler (use the frequency order to *separate* equal items).
- 274 H-Index, 164 Maximum Gap (bucket by a bounded integer key).

## Edge cases

- All characters different (any order is valid).
- Equal frequencies (groups must not interleave).
- Upper/lower case and digits.

## Related problems

- 347 Top K Frequent Elements, 1636 Sort Array by Increasing Frequency, 767 Reorganize String, 692.
