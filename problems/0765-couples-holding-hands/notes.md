## The task

`2n` people sit in a row of seats; persons `2k` and `2k + 1` form a couple. Seats `(0, 1)`, `(2, 3)`, … are
sofas. A swap exchanges any two people. Return the minimum number of swaps so that every couple shares a sofa.

## Background

**The partner of `x` is `x ^ 1`** (flip the lowest bit: 0 ↔ 1, 2 ↔ 3, …), and the couple number of `x` is
`x / 2`.

**The graph view gives the answer as a formula.** Make each **couple** a node. Each sofa holds two people; draw
an edge between their couples (a loop if they are a couple already). Every node has degree 2 (each couple's two
members sit on some sofas), so the graph splits into **cycles**. A cycle of `k` couples is `k` couples
entangled over `k` sofas, and:

- one swap can at best split a cycle into two (it fixes one sofa);
- so a cycle of size `k` needs exactly `k − 1` swaps.

```text
answer = Σ (size of each component − 1) = (number of couples) − (number of components)
```

Union-find over couples counts the components directly.

**The greedy that achieves it.** Go through the sofas left to right. If the two people on a sofa are not a
couple, **swap the partner of the first person into the second seat**. This fixes the sofa for good with one
swap and never disturbs an earlier sofa. Each such swap removes one couple from its cycle, so the greedy uses
exactly `k − 1` swaps per cycle: optimal. A position map (`person → seat`), updated on every swap, finds the
partner in O(1).

*Why fixing a sofa is never wasteful:* every sofa that holds a non-couple must be touched by some swap; fixing
it immediately with one swap is the best any strategy can do for it.

**The same counting** (elements − cycles) gives the minimum swaps to sort a permutation, problems 1247, 2471
and the classic "minimum swaps to sort an array".

## Approaches

### 1. For each pair of seats, swap the partner of the first person into the second seat if needed

**Complexity.** O(n) time, O(n) space for the position map.

**Choose it when** asked this question.

<!-- code: greedy_fix_left_to_right -->

### 2. Union the two couples found on each sofa; the answer is couples minus components

**Complexity.** O(n·α(n)) time, O(n) space.

**Choose it when** explaining why the greedy is optimal.

<!-- code: union_find_couples -->

## The general form

*Minimum swaps to reach a target arrangement = elements − cycles of the induced permutation.*

- 765 Couples Holding Hands (cycles of couples).
- 2471 Minimum Number of Operations to Sort a Binary Tree by Level (cycles per level).
- 1247 Minimum Swaps to Make Strings Equal (pair up mismatches).
- 854 K-Similar Strings (letters repeat: BFS over states instead).
- 41 First Missing Positive, 448 (cyclic placement by swapping).

## Edge cases

- Already correct seating (0), including couples seated in reverse order.
- One long cycle through all sofas (n − 1 swaps).
- Several independent cycles.

## Related problems

- 2471, 1247 Minimum Swaps to Make Strings Equal, 547 Number of Provinces, 854 K-Similar Strings.
