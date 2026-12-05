## The task

Stones lie at distinct positions on a line. A move takes an **endpoint** stone (smallest or largest
position) and puts it on a free position where it is **no longer an endpoint**. The game ends when no move
is possible (the stones are consecutive). Return the minimum and maximum number of moves.

## Background

Sort the positions `s[0] < … < s[n−1]`.

**Maximum.** A move of the left endpoint must jump past `s[1]`: the free cells between `s[0]` and `s[1]` are
lost for good. After that first move, the game can be played so that every remaining free cell is filled
one move at a time. So the best first move sacrifices the **smaller** outer gap:

```text
max = max( free cells in [s[1], s[n−1]],  free cells in [s[0], s[n−2]] )
    = max( s[n−1] − s[1] − (n − 2),  s[n−2] − s[0] − (n − 2) )
```

**Minimum.** In the end the stones occupy `n` consecutive cells. Choose that final block to contain as many
stones as possible already: slide a window of length `n` over the sorted positions (two pointers). If the
window holds `k` stones, `n − k` stones must be moved in, and in general `n − k` moves suffice.

**The one exception.** Suppose `n − 1` stones are already consecutive and the remaining stone lies outside,
more than one free cell away. The window count says 1 move, but the only free cell next to the block is its
outer end, and a stone placed there would still be an endpoint: not allowed. Two moves are needed: move the
block's far end stone to the cell just beyond the free cell next to the block (leaving a hole of one cell),
then drop the lone stone into the hole. Example `1 2 3 4 10`: `1 → 6`, then `10 → 5`.

```text
window with n − 1 stones spanning exactly n − 1 cells  →  2 moves
any other window                                       →  n − (stones inside)
```

If the lone stone is exactly two cells from the block, another window (spanning `n` cells and holding all
but one stone) gives the correct answer 1, and the minimum over all windows picks it up.

**Technique.** Sorting plus a sliding window over **positions** (window length measured in coordinates, not
in elements): 2009 (minimum operations to make the array continuous) is the same window without the
endpoint rule.

## Approaches

### 1. Maximum: give up the smaller outer gap, then use every other free cell. Minimum: the fullest window of n consecutive positions, with one special case

**Complexity.** O(n log n) time.

<!-- code: window_and_end_gaps -->

## The general form

See [problem 1033](../1033-moving-stones-until-consecutive/README.md).

- 1040 Moving Stones Until Consecutive II.
- 1033 Moving Stones Until Consecutive (three stones).
- 2009 Minimum Number of Operations to Make Array Continuous.
- 1151 Minimum Swaps to Group All 1's Together (window of fixed size).

## Edge cases

- Already consecutive (`[0, 0]`).
- `n − 1` consecutive stones and one far away (minimum 2).
- `n − 1` consecutive stones and one exactly two cells away (minimum 1).
- Three stones (agrees with 1033 for these rules).

## Related problems

- 1033, 2009, 1151.
