## The task

Return the k-th smallest integer in the range `[1, n]` when the integers are sorted in **dictionary order**
(as strings), for n and k up to 10⁹.

## Background

[Problem 386](../0386-lexicographical-numbers/README.md) lists the numbers 1 … n in dictionary order by walking
the **digit trie** in preorder (children of `x` are `10x … 10x + 9`). Walking `k` steps is O(k), up to 10⁹:
too slow. The k-th element must be reached **without visiting the ones before it**.

**Count a whole subtree, then skip or enter it.** Standing on a number `cur`, let `size` be the number of
integers in `[1, n]` that start with the digits of `cur` (its subtree, itself included).

```text
if size ≤ k:     the k-th number is not in this subtree:   k −= size,   cur += 1      (next sibling)
else:            it is inside:                             k −= 1,      cur *= 10     (first child)
```

`k` is counted as "steps still to make" (start with `k − 1`). Each descent consumes one step (moving from `cur`
to its first child), each skip consumes the whole subtree.

**Counting a subtree in O(log n).** On each level of the trie, the numbers with prefix `p` form a contiguous
range:

```text
level 0:  [p, p + 1)            level 1:  [10p, 10p + 10)          level 2:  [100p, 100p + 100)   …
```

Add up the sizes of these ranges, cutting each one off at `n`:
`count += min(n + 1, next) − first`, then multiply `first` and `next` by 10 until `first > n`.

**Cost.** At most 10 levels of descent, at most 9 sibling skips per level, each with a count that takes at most
10 steps: under a thousand operations for any input. `first` and `next` exceed 32 bits before the loop ends:
use 64-bit integers.

**The technique: order statistics by counting.** *To find the k-th item of an ordered structure, compare `k`
with the size of the next block and either skip the block or go inside it.* The same reasoning gives the k-th
permutation (problem 60, blocks of (n − 1)! permutations), the k-th node of a tree with subtree sizes, the n-th
digit of the integer sequence (400) and binary search itself.

## Approaches

### 1. Walk the digit trie, counting the numbers under each prefix and skipping whole subtrees

**Complexity.** O(log² n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: count_and_skip -->

### 2. Move to the next number in dictionary order k - 1 times

**Complexity.** O(k): fine for small k, far too slow at the limits (marked slow). It is problem 386 stopped
early, and the reference for the tests.

<!-- code: step_by_step -->

## The general form

See [problem 386](../0386-lexicographical-numbers/README.md) (the digit trie) and
[problem 400](../0400-nth-digit/README.md) (skip whole groups by counting).

| Problem | Blocks that are counted and skipped |
|---|---|
| 440 K-th Smallest in Lexicographical Order | subtrees of the digit trie |
| 60 Permutation Sequence | permutations sharing a first element: (n − 1)! each |
| 400 Nth Digit | numbers with the same number of digits |
| 230 Kth Smallest Element in a BST (with subtree sizes) | left subtrees |
| 1415 The k-th Lexicographical String of All Happy Strings | strings sharing a prefix: 2^(remaining length) |
| 668, 378, 719 | values ≤ mid (binary search on the value with a count) |

## Edge cases

- k = 1 (the answer is 1).
- k = n (the last number in dictionary order: the largest number consisting of as many 9s as possible, or the
  appropriate prefix when n cuts the last level).
- A subtree whose deepest level is cut off by `n`.
- Counts and prefixes that exceed 32 bits.

## Related problems

- 386 Lexicographical Numbers, 60 Permutation Sequence, 400 Nth Digit, 668 Kth Smallest Number in Multiplication
  Table.
