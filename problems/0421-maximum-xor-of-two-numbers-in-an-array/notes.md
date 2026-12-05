## The task

Return the maximum value of `nums[i] XOR nums[j]` over all pairs (`i ≤ j`) of an array of non-negative integers
below 2³¹.

## Background

All pairs is O(n²): too slow for n = 2·10⁵. Both fast solutions rest on the same principle:

**A larger number is decided by its highest bits.** A 1 in a higher bit position beats any combination of lower
bits. So build the answer **from the most significant bit downwards**, at each bit asking: *can this bit of the
XOR be 1, given the higher bits already fixed?* If yes, keep it; a later bit can never compensate for giving it
up.

**Solution 1: a binary trie.** Store the numbers as paths of bits, highest first (a trie over the alphabet
{0, 1}, depth 31). For a number `x`, the best partner is found by walking down the trie and, at each level,
**preferring the child with the opposite bit** (that makes this bit of the XOR equal to 1); if it does not
exist, take the same bit. One walk per number: O(31·n). The trie is the natural structure for "find the stored
key that is best for this query, bit by bit".

**Solution 2: prefixes in a hash set.** Decide the answer's bits without a trie. Suppose the best achievable
value of the top bits is `best`. To test whether the next bit can also be 1, set `candidate = best | bit` and
ask whether two numbers exist whose **prefixes** (the top bits, obtained with a mask) XOR to `candidate`. By
the identity

```text
p ^ q = c   ⟺   q = p ^ c
```

this is a two-sum-style lookup: put all prefixes in a set and check, for each prefix `p`, whether `p ^ candidate`
is in the set. 31 rounds of O(n).

The identity `a ^ b = c ⟺ a ^ c = b` (XOR is its own inverse) is the workhorse of XOR problems: it turns
"find a pair with XOR equal to c" into a hash lookup, exactly as `target − x` does for sums.

## Approaches

### 1. Decide the answer bit by bit from the top, testing each candidate with a set of prefixes

**Complexity.** O(31·n) time, O(n) space.

**Choose it when** you want the short solution.

<!-- code: prefix_set_greedy -->

### 2. Binary trie: for each number walk towards the opposite bits

**Complexity.** O(31·n) time and trie nodes.

**Choose it when** queries arrive online, or the problem adds constraints (limits on the partner, deletions):
the trie extends, the set trick does not.

<!-- code: binary_trie -->

## The general form

*Maximise an XOR by fixing bits from the top:*

- 421 Maximum XOR of Two Numbers in an Array.
- 1707 Maximum XOR With an Element From Array (partner ≤ limit: sort queries, insert offline).
- 1803 Count Pairs With XOR in a Range (trie with counts).
- 2935 Maximum Strong Pair XOR II (trie with deletions, sliding window).
- 1938 Maximum Genetic Difference Query (trie along a DFS path).
- 1310 XOR Queries of a Subarray, 1442 (prefix XOR + the same identity).

## Edge cases

- A single element (the only pair is with itself: 0).
- All elements equal.
- The best pair not containing the largest element.
- Values using bit 30.

## Related problems

- 1707 Maximum XOR With an Element From Array, 1803 Count Pairs With XOR in a Range, 208 Implement Trie, 1 Two
  Sum.
