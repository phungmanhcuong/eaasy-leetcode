## The task

`order` lists distinct letters in a custom order. Permute the letters of `s` so that letters appearing in
`order` occur in that relative order; letters not in `order` may be placed anywhere. Return any valid
permutation.

## Background

**Sorting with a custom alphabet.** Two standard ways.

**1. Counting sort.** The alphabet is tiny (26 letters), so count the letters of `s`, then write them out:
for each letter of `order`, as many copies as were counted; finally every letter that `order` does not mention.
O(n + m), no comparisons.

**2. Comparison sort with a rank key.** Map each letter to its index in `order` (unmentioned letters get a
rank beyond the end) and sort `s` by that key. O(n log n). This is the general recipe for "sort by a given
priority list": *turn the list into a `value → rank` map, then sort by rank* (1122 relative sort array, 953
alien dictionary check).

**Checking the answer.** Several outputs are valid (the unordered letters can go anywhere), so the tests check
the two properties: the result is a permutation of `s`, and the letters that occur in `order`, read from left
to right, have non-decreasing rank.

**Counting sort versus comparison sort.** When keys come from a small known universe, counting (or bucket)
sort beats the O(n log n) bound of comparison sorts, because it never compares elements. It is the idea behind
75 (three colours), 274 (h-index), 451 (frequency buckets) and radix sort.

## Approaches

### 1. Count the letters of s; emit them in the order given, then the letters that the order does not mention

**Complexity.** O(n + m) time, O(1) extra space (26 counters).

**Choose it when** asked this question.

<!-- code: count_then_emit -->

### 2. Sort the letters of s by their position in the order

**Complexity.** O(n log n) time.

**Choose it when** the alphabet is large or the code should be minimal.

<!-- code: sort_by_rank -->

## The general form

*Sort by a priority list: rank map + sort, or counting when the key universe is small.*

- 791 Custom Sort String (letters).
- 1122 Relative Sort Array (integers; the rest ascending).
- 953 Verifying an Alien Dictionary (compare words under a custom alphabet).
- 75 Sort Colors (three keys: counting or three-way partition).
- 451 Sort Characters By Frequency (bucket by count).

## Edge cases

- Letters of `s` that `order` does not contain (anywhere).
- Letters of `order` that `s` does not contain (ignored).
- Repeated letters in `s` (all copies together).

## Related problems

- 1122 Relative Sort Array, 953 Verifying an Alien Dictionary, 451, 75 Sort Colors.
