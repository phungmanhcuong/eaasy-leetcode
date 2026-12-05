## The task

A *super ugly number* is a positive integer whose prime factors all belong to a given list `primes`. Return the
n-th such number in increasing order (1 is the first).

## Background

[Problem 264](../0264-ugly-number-ii/README.md) with `k` primes instead of the fixed three. Read its background
first: the sequence generates itself, since every element except 1 is an earlier element times one of the
primes, and the full sequence is the **merge** of the `k` sorted streams `ugly × p`.

**k pointers.** Keep, for each prime `p_j`, an index `idx[j]` into the sequence: `ugly[idx[j]] · p_j` is that
prime's smallest candidate not yet used. The next super ugly number is the minimum over the `k` candidates;
every prime that produced it advances (all of them, to skip duplicates such as `6 = 2·3 = 3·2`). Finding the
minimum costs O(k) per element: O(n·k) in total.

**A heap for the minimum.** With many primes (up to 100 here, more elsewhere) the O(k) scan can be replaced by a
min-heap of `(candidate, prime, index)`: this is the k-way merge of problem 23. Pop the smallest; push that
prime's next candidate. Duplicates show up as several heap entries with the same value: pop them all before
moving on. O(log k) per heap operation.

Which is faster in practice depends on `k` and on how many duplicates occur: with small `k` the plain scan wins
(better constants, no allocation), which is why problem 264 used three pointers.

**Size of the numbers.** The answer fits in 32 bits by the problem's guarantee; candidates one step ahead may
not, so the Java versions compute in `long`.

## Approaches

### 1. One pointer per prime (the k-way version of Ugly Number II)

**Complexity.** O(n·k) time, O(n + k) space.

**Choose it when** asked this question; simplest, and fast for the given limits.

<!-- code: k_pointers -->

### 2. Min-heap of (candidate, prime, index): each candidate is produced once

**Complexity.** O((n + duplicates) · log k).

**Choose it when** `k` is large.

<!-- code: min_heap -->

## The general form

See the "produce in increasing order" list in problem 264 and the k-way merge table in problem 23.

## Edge cases

- n = 1 (always 1).
- A single prime (the sequence is its powers).
- Values produced by several primes (counted once).
- Candidates that exceed 32 bits before the answer does.

## Related problems

- 264 Ugly Number II, 263 Ugly Number, 23 Merge k Sorted Lists, 373 Find K Pairs with Smallest Sums.
