## The task

With **at most one swap** of two characters of the string, maximise the length of the longest substring
consisting of a single repeated character. Return that length.

## Background

**Think in runs.** Split the string into maximal runs of equal letters. One swap can improve a run in two
ways:

1. **Extend a run by one**: bring another copy of the same letter to one of its ends.
2. **Merge two runs** of the same letter that are separated by **exactly one** character: replace the
   separator by another copy.

**The cap: the total count of the letter.** A block of letter `c` can never be longer than `total[c]`. The
cap also takes care of where the swapped-in copy comes from:

```text
extend:  min(run + 1,            total[c])
merge:   min(run₁ + run₂ + 1,    total[c])
```

- If a spare copy exists outside the run(s), the `+1` is real.
- If not, `total[c]` equals `run` (or `run₁ + run₂`), and the formula returns exactly that: for a merge
  without a third copy, the separator is swapped with the far end of one of the two runs, giving
  `run₁ + run₂`.

**A gap of two or more characters cannot be bridged** with one swap.

**Cost.** One pass to build the runs, one pass over them: O(n).

**Alternative.** For each letter separately, a sliding window containing at most one foreign character,
capped by `total[c]`: O(26 · n). (Compare 1004 / 424, where *changes* rather than swaps are allowed and no
cap is needed.)

## Approaches

### 1. Split into runs; a run can grow by one, two runs of the same letter separated by one character can merge, both capped by the letter's total count

**Complexity.** O(n) time, O(n) space for the runs.

<!-- code: runs_and_gaps -->

## The general form

*Longest block after a limited edit: reason on runs, their neighbours, and global supply.*

- 1156 Swap For Longest Repeated Character Substring (one swap, supply-limited).
- 424 Longest Repeating Character Replacement (k replacements).
- 1004 Max Consecutive Ones III, 487 Max Consecutive Ones II.
- 2024 Maximize the Confusion of an Exam.
- 1493 Longest Subarray of 1's After Deleting One Element (merge across one gap).

## Edge cases

- All letters equal (no swap needed).
- Two runs with nothing to spare (merge by moving a letter from one end).
- Gaps of two or more.
- A letter occurring once.

## Related problems

- 424 Longest Repeating Character Replacement, 1493, 487.
