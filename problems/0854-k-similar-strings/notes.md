## The task

`s1` and `s2` are anagrams (letters `a`-`f`, length ≤ 20). Return the minimum number of swaps of two positions
in `s1` needed to turn it into `s2`.

## Background

**Without repeated letters this is easy.** The required rearrangement is a permutation; a cycle of length `c`
needs `c − 1` swaps, so the answer is `n − (number of cycles)` (problem 765). **With repeated letters** the
"permutation" is not unique: each letter can be sent to any of several positions, and choosing well means
decomposing the mismatch graph into as **many cycles as possible**: an NP-hard problem in general. Hence a
search; the small length makes it feasible.

**BFS over strings, with moves restricted so the search stays small.** A naive BFS tries all `n²` swaps per
state. Three observations prune it:

1. **Fix positions from left to right.** In any optimal solution the swaps can be reordered so that the first
   wrong position is repaired first. So from each state consider only swaps involving the **first mismatched
   index `i`**.
2. **Swap in a letter that belongs there.** Position `i` must receive `s2[i]`: only swap with a `j > i` where
   `cur[j] == s2[i]`.
3. **Do not break a correct position.** Skip `j` if `cur[j] == s2[j]` already.

Each BFS level is one swap; the first time the target appears, its level is the answer.

**A further pruning (used in the DFS).** If some `j` fixes **both** positions at once (`cur[i] == s2[j]` as
well: a 2-cycle), taking it is never worse than any other choice: stop trying alternatives. Together with a
branch-and-bound cut-off (`swaps + 1 ≥ best`) the depth-first version explores very few states.

**Scale.** The state space is bounded by the number of arrangements, but with rules 1-3 the frontier stays
tiny for n = 20 and six letters.

## Approaches

### 1. BFS over strings: always repair the first position that differs, by swapping in a letter that belongs there

**Complexity.** Exponential in the worst case; small in practice.

**Choose it when** asked this question.

<!-- code: bfs_fix_first_mismatch -->

### 2. Depth-first search with the same move rule and a best-so-far cut-off

**Complexity.** Exponential, strongly pruned; O(n) memory.

**Choose it when** memory matters or to show branch and bound.

<!-- code: dfs_with_bound -->

## The general form

*Minimum number of swaps to transform one arrangement into another:*

| Situation | Method |
|---|---|
| distinct elements (a permutation) | n − number of cycles (765, 2471) |
| adjacent swaps only | number of inversions (merge sort / Fenwick) |
| repeated elements, any swap (854) | search with forced moves |
| two strings over {x, y} (1247) | count the two kinds of mismatch |
| swaps restricted to allowed pairs (1202) | sort within connected components |

## Edge cases

- Equal strings (0).
- Disjoint 2-cycles (one swap each).
- A single long cycle (length − 1).
- Many repeated letters (several candidate partners for one position).

## Related problems

- 765 Couples Holding Hands, 1247 Minimum Swaps to Make Strings Equal, 839 Similar String Groups, 1202.
