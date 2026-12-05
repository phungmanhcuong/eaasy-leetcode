## The task

For each query `[l, r]`, is `nums[l..r]` valid: exactly `k` different values, each appearing an even number of times?

## Background

**Even counts with XOR.** Give every value a fixed, random-looking 64-bit tag. XOR-ing a tag an even number of times cancels it out. So when every
count in a range is even, the XOR of the tags in it is 0. With prefix XORs that is `px[r + 1] == px[l]`. A non-zero result is possible only when some
count is odd; a false "0" needs an unlucky tag collision, which is about 1 in 2⁶⁴ per query.

**Distinct values per range.** Answer the queries sorted by their right end. While sweeping right, keep a 1 at the last position of each value seen
(and remove the 1 at its previous position). The number of 1s in `[l, r]` is the number of different values, read from a Fenwick tree.

## Approaches

### 1. Give every value a random-looking 64-bit tag; all counts in a range are even exactly when the XOR of the tags in it is 0, which prefix XORs answer in O(1); count the distinct values in each range offline, sorting queries by right end and keeping only each value's last position in a Fenwick tree

**Complexity.** O((n + q) log n).

<!-- code: hash_and_fenwick -->

## The general form

*"Every count is even": XOR hashing with prefix XORs. "How many distinct values": offline sweep keeping each value's last position.*

- 4033 Valid K-Unique Subarrays I.
- 1371 Find the Longest Substring Containing Vowels in Even Counts.

## Edge cases

- Even counts but the wrong number of values (false).

## Related problems

- 1371, 2031.
