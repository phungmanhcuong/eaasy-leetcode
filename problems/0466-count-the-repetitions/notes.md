## The task

`[s, n]` denotes the string `s` written `n` times. Given `s1, n1, s2, n2`, return the largest `m` such that
`[[s2, n2], m]` can be obtained from `[s1, n1]` by deleting characters (is a subsequence of it).

## Background

**Reduce to counting copies of `s2`.** By the greedy subsequence matching of problem 392, scan `[s1, n1]` once
and match the characters of `s2` cyclically; every time `s2` is completed, count one. If `c` copies of `s2` fit,
the answer is `c / n2` (integer division).

**The obstacle is size.** `n1` is up to 10⁶ and `s1` up to 100 characters: the straightforward scan is 10⁸
steps. The repetition has to be exploited.

**The state after each copy of `s1`.** After processing a whole copy of `s1`, everything that matters for the
future is one number: the **position `j` in `s2`** that is waiting to be matched. What happens during the next
copy of `s1` depends only on `j`.

**Pigeonhole → cycle.** `j` has only `len(s2)` possible values. After at most `len(s2) + 1` copies of `s1`,
some value of `j` must **repeat**. From the first occurrence to the second, a certain number of `s1`-copies
were consumed and a certain number of `s2`-copies completed, and from now on exactly the same thing will happen
again and again:

```text
copies:   prefix  |  cycle  |  cycle  |  …  |  cycle  |  tail
```

So: simulate copy by copy, recording for each `j` the pair *(copies of s1 consumed, copies of s2 completed)*.
On the first repeat, compute the cycle's length and yield, **jump over as many whole cycles as fit**, and
simulate the few remaining copies normally.

At most about `2·len(s2)` copies of `s1` are ever simulated: O(len(s1)·len(s2)) work regardless of `n1`.

**The technique.** *A long deterministic process whose future depends on a small state must eventually cycle;
find the cycle and skip ahead.* The same idea solves 957 (Prison Cells After N Days), 1015, and the "jump n
steps" problems where n is astronomically large.

## Approaches

### 1. Simulate copies of s1, remember the position in s2 after each; fast-forward once a position repeats

**Complexity.** O(len(s1) · len(s2)) time, O(len(s2)) space.

**Choose it when** asked this question.

<!-- code: find_the_cycle -->

### 2. Scan all n1 copies of s1 character by character

**Complexity.** O(n1 · len(s1)): up to 10⁸ steps (marked slow). The direct statement and the reference for the
tests.

<!-- code: simulate_all -->

## The general form

*Skip ahead in a periodic process by detecting a repeated state:*

- 466 Count The Repetitions (state = position in `s2` after each copy of `s1`).
- 957 Prison Cells After N Days (state = the row of cells).
- 2029-style and 1997 problems with huge step counts.
- 202 Happy Number, 287 (a repeated state means a cycle: Floyd).
- Binary lifting (1483 Kth Ancestor of a Tree Node) when jumps of 2ᵏ steps are tabulated instead.

## Edge cases

- A character of `s2` that never occurs in `s1` (0).
- Fewer copies of `s2` than `n2` (0).
- `n1` too small for any cycle to appear (plain simulation finishes first).
- A cycle that spans several copies of `s1`.

## Related problems

- 392 Is Subsequence, 957 Prison Cells After N Days, 686 Repeated String Match, 459 Repeated Substring Pattern.
