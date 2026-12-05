## The task

A sorted array (with duplicates) must be split into subsequences, each consisting of **consecutive integers**
and of **length at least 3**. Every element belongs to exactly one subsequence. Decide whether this is possible.

## Background

Process the numbers in ascending order. For each number `x` there are two choices: **append it** to a
subsequence that ends with `x − 1`, or **start a new subsequence** with it.

**Rule 1: extend if you can.** A new subsequence creates an obligation (two more numbers are needed);
extending never does. If a solution starts a new chain at `x` while some chain ends at `x − 1`, joining the two
gives another valid solution. So appending is never worse.

**Rule 2 (when several chains end at `x − 1`): extend the shortest.** The short ones are the ones still at risk
of ending below length 3.

Two implementations follow from these rules.

**(a) Look ahead when starting.** Keep `left[v]` (unused copies) and `ending[v]` (number of *already valid*
chains ending at `v`). For `x`: if a chain ends at `x − 1`, extend it. Otherwise a new chain is needed, and it
must reach length 3: **take `x + 1` and `x + 2` immediately** (if either is missing, fail). Because new chains
are born with length 3, every chain in `ending` is valid and rule 2 is not needed. O(n) with hash maps.

**(b) Heaps of lengths.** For each value keep a min-heap with the lengths of the chains ending there. For `x`:
pop the shortest chain ending at `x − 1` (if any), push its length + 1 under `x`; else push 1. At the end every
remaining length must be at least 3. O(n log n), and a direct transcription of the two rules.

**A constant-memory variant** processes groups of equal values and tracks only how many chains of length 1, 2
and ≥ 3 end at the previous value.

*Greedy with obligations:* the same thinking solves 846 / 1296 (hands of consecutive cards: the smallest
remaining card must start a group).

## Approaches

### 1. Append each number to a subsequence ending just before it if one exists; otherwise start a new one of length 3

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: greedy_extend_first -->

### 2. For each ending value a min-heap of lengths: always extend the shortest subsequence

**Complexity.** O(n log n) time.

**Choose it when** you want the lengths explicitly (the minimum length could be reported, for example).

<!-- code: shortest_chain_heaps -->

## The general form

*Partition sorted values into runs of consecutive numbers:*

| Problem | Constraint on the runs | Greedy |
|---|---|---|
| 659 Split Array into Consecutive Subsequences | length ≥ 3 | extend first; start only with two reserved successors |
| 846 Hand of Straights / 1296 | length exactly k | the smallest remaining value starts a run of k |
| 128 Longest Consecutive Sequence | (find the longest) | start only at values with no predecessor |
| 1121 Divide Array Into Increasing Sequences | length ≥ k, strictly increasing | counting argument on the most frequent value |

## Edge cases

- Fewer than 3 elements.
- A duplicate with nothing after it (`[1, 2, 3, 3]`).
- A value that must extend rather than start (`[1, 2, 3, 4, 5]`).
- Gaps between runs.

## Related problems

- 846 Hand of Straights, 1296 Divide Array in Sets of K Consecutive Numbers, 128 Longest Consecutive Sequence.
