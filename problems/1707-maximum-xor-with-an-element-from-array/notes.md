## The task

For each query `(x, m)`, return the largest `x XOR num` over the numbers `num ≤ m` in the array, or −1 if
there is none.

## Background

**Biggest XOR: a bit trie.** Store the numbers bit by bit (from the highest bit) in a binary tree. To get the
biggest XOR with `x`, walk down choosing the **opposite** bit of `x` whenever it exists: a 1 in a higher bit
beats anything in the lower bits. This is [problem 421](../0421-maximum-xor-of-two-numbers-in-an-array/README.md).

**The limit `m`: answer the queries offline.** Sort the queries by `m` and the numbers by value. Before each
query, insert every number `≤ m` into the trie. Then the trie holds exactly the allowed numbers. (The same
"sort by limit" trick as [problem 1697](../1697-checking-existence-of-edge-length-limited-paths/README.md).)

## Approaches

### 1. Sort the numbers and the queries by their limit; insert numbers up to each limit into a bit trie, then walk the trie taking the opposite bit whenever possible

**Complexity.** O((n + q) · 30) plus sorting.

<!-- code: offline_trie -->

## The general form

*Best XOR partner: a bit trie. With a limit on which items count: sort the queries by the limit (offline).*

- 1707 Maximum XOR With an Element From Array.
- 421 Maximum XOR of Two Numbers in an Array.
- 1697 Checking Existence of Edge Length Limited Paths.

## Edge cases

- A limit below every number (−1).
- Large numbers (30 bits).

## Related problems

- 421, 1697.
