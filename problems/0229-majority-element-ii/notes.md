## The task

Return every value that appears **more than ⌊n/3⌋ times** in an array. The follow-up asks for linear time and
constant extra memory.

## Background

**How many answers can there be?** If three different values each appeared more than n/3 times, there would be
more than n elements. So **at most two** values qualify. In general at most `k − 1` values can appear more than
`n/k` times: that bounds the memory an algorithm needs.

**Boyer-Moore voting, generalised** (problem 169 was the case k = 2). Cancel elements in groups of **three
different values**. A value with more than n/3 copies cannot be entirely cancelled: each cancellation removes at
most one of its copies and removes three elements in total, so at most n/3 cancellations ever happen.

The one-pass form keeps two candidates with counters:

```text
x equals a candidate:        its counter + 1
a counter is 0:              x becomes that candidate, counter 1
otherwise:                   both counters − 1        (x and one copy of each candidate cancel)
```

**The verification pass is mandatory.** In problem 169 a majority was guaranteed. Here nothing is guaranteed:
the two survivors are merely the only values that *could* qualify. `[1, 2, 3, 4, 5, 6, 7, 7]` leaves candidates
that occur once or twice. A second pass counts them for real.

**Implementation traps.**

- **Order of the tests.** "Is `x` one of the candidates?" must be checked for both candidates **before** an empty
  slot is filled; otherwise the same value can occupy both slots (`[1, 1, 1, …]` with both candidates 1), and one
  qualifying value is lost or reported twice.
- **Initial candidate values.** A candidate slot with counter 0 is empty, whatever number it holds. Comparing
  `x == a` without checking `countA > 0` treats the initial 0 as a real candidate, which goes wrong for inputs
  that contain 0.

This is the **Misra-Gries** summary with two counters; with `k − 1` counters it finds every value more frequent
than n/k in a single pass over a stream.

## Approaches

### 1. Boyer-Moore voting with two candidates, then a verifying pass

**Complexity.** Two passes: O(n) time, O(1) space.

**Choose it when** the follow-up is asked.

<!-- code: two_candidates -->

### 2. Count with a hash map

**Complexity.** O(n) time, O(n) space.

**Choose it when** memory is no concern; it is the reference version and extends to any threshold.

<!-- code: hash_map -->

## The general form

See [problem 169](../0169-majority-element/README.md): *find the values more frequent than n/k with k − 1
counters, then verify.* Frequency-threshold relatives: 347 Top K Frequent Elements, 1287 Element Appearing More
Than 25% In Sorted Array (sorted input: check a few fixed positions with binary search), 1157 Online Majority
Element In Subarray.

## Edge cases

- No value qualifies; exactly n/3 copies (not enough).
- Two qualifying values.
- All elements equal (one answer, not two).
- The value 0 in the input.
- Very short arrays (n = 1, 2).

## Related problems

- 169 Majority Element, 347 Top K Frequent Elements, 1287 Element Appearing More Than 25% In Sorted Array.
