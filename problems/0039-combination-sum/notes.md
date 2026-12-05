## The task

Given distinct positive integers and a target, return every combination of them that adds up to the target. A
number may be used any number of times. Two combinations are the same when they use each number equally often, so
`[2, 2, 3]` and `[3, 2, 2]` count once.

## Background

**Combinations, not sequences.** The search must not produce both `[2, 3]` and `[3, 2]`. The standard cure is to
generate each combination in **one canonical order** (non-decreasing position in the candidate list): after
choosing candidate `i`, only candidates with index `≥ i` may follow. A single `start` parameter enforces that,
and no "seen" set of results is ever needed.

What `start` becomes in the recursive call defines the family:

| Recursive call | Meaning | Problem |
|---|---|---|
| `build(i, …)` | the same element may be taken again | 39 (this one) |
| `build(i + 1, …)` | each element at most once | 40, 78, 77 |
| `build(0, …)` | order matters: sequences | 377 (counted, with DP) |

**Pruning.** With sorted candidates, the loop can stop at the first candidate larger than what remains: every
later one is larger still. Without the sort the test must be `continue`, and whole branches are entered for
nothing.

**The other view: unbounded knapsack.** "Reach a total with unlimited copies of the items" is the coin-change
structure. The table `ways[s]` is built candidate by candidate; having the *candidate* in the outer loop is what
makes it count combinations instead of ordered sequences (see 518 Coin Change II against 377).

## Approaches

### 1. Backtracking over sorted candidates with a start index

**Complexity.** Proportional to the size of the search tree, which is bounded by the number of answers times the
depth (target / smallest candidate), plus the pruned dead ends. The constraints promise fewer than 150 answers.
Extra space: the recursion depth.

**Choose it when** the combinations themselves are wanted: it never stores partial answers that lead nowhere.

<!-- code: backtracking -->

### 2. Table of combinations per sum (unbounded knapsack)

`ways[s]` lists every combination with sum `s`. For each candidate `c` and each `s` from `c` upward, extend every
combination of `ways[s − c]` by `c`. Going **upward** in `s` lets `c` be used several times.

**Complexity.** It builds the lists for *every* sum up to the target, also for sums that never lead to the
target, so it does more work and uses more memory than backtracking.

**Choose it when** only the **number** of combinations is asked (store counts instead of lists: 518), or the
answers for all totals up to the target are needed.

<!-- code: dp_build_lists -->

## The general form

*Enumerate the selections that satisfy a sum constraint:* the backtracking template of problem 17 with two
additions, a `start` index (canonical order) and a `remaining` budget (pruning).

- 40 Combination Sum II: each element once, input has duplicates → `i + 1` and "skip equal neighbours at the same
  level" (the rule from 3Sum).
- 216 Combination Sum III: fixed size `k`, digits 1–9.
- 77 Combinations, 78 Subsets, 90 Subsets II: no sum, only the `start` index.
- 322 / 518 Coin Change: the same structure when only the minimum or the count is asked: dynamic programming.

## Edge cases

- No combination exists.
- A candidate equal to the target.
- Candidates given unsorted.
- One candidate used many times.

## Related problems

- 40 Combination Sum II, 216 Combination Sum III, 377 Combination Sum IV, 518 Coin Change II, 78 Subsets.
