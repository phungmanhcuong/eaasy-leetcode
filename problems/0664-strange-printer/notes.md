## The task

A printer prints, in one turn, a run of **one repeated character** over any range of positions, overwriting
what was there. Return the minimum number of turns to produce the string `s`.

## Background

**Interval DP.** Let `turns(i, j)` be the minimum for the substring `s[i … j]`. Two facts shape the recurrence:

- some optimal plan prints the character of the **leftmost position first**, starting exactly at `i` (turns can
  be reordered and trimmed so that earlier turns are the wider ones);
- that first turn may extend to the right and also provide a later position `k` with `s[k] = s[i]`.

**Recurrence on the first character.**

```text
turns(i, j) = min(  1 + turns(i+1, j)                              s[i] printed by a turn of its own
                    turns(i+1, k−1) + turns(k, j)   for s[k]=s[i]   s[i] shares the turn that prints s[k]  )
```

In the second line the turn that prints `s[k]` (counted inside `turns(k, j)`) is stretched back to `i`; the
part between is printed afterwards on top, independently of the rest.

**Recurrence on equal ends** (an equivalent formulation):

```text
s[i] = s[j]:   turns(i, j) = turns(i, j−1)                         the first turn covers both ends for free
otherwise:     turns(i, j) = min over k of turns(i, k) + turns(k+1, j)
```

Both are O(n³) with n ≤ 100. Collapsing runs of equal characters first (`aaabbb` → `ab`) shrinks `n` without
changing the answer.

**Why greedy fails.** `abab` needs 3, `abcabc` needs 5: which equal letters should share a turn depends on what
lies between them, and only the DP weighs the alternatives.

**Family.** 546 Remove Boxes is the harder sibling (the state needs a third parameter because the gain from
merging depends on how many equal items have accumulated); 1000 and 312 are the other standard interval DPs.

## Approaches

### 1. Interval DP: print s[i] alone, or let it share a turn with a later equal character

**Complexity.** O(n³) time, O(n²) space.

**Choose it when** asked this question.

<!-- code: interval_dp_first_char -->

### 2. Top-down: equal ends cost nothing extra; otherwise split the interval

**Complexity.** O(n³) time, O(n²) space.

**Choose it when** the shorter recurrence is easier to justify.

<!-- code: memo_equal_ends -->

## The general form

See the interval-DP table in [problem 546](../0546-remove-boxes/README.md).

- 664 Strange Printer (equal characters share a turn).
- 546 Remove Boxes (equal boxes merge for a quadratic reward).
- 312 Burst Balloons (choose the last element of the interval).
- 1000 Minimum Cost to Merge Stones, 1547 Minimum Cost to Cut a Stick.
- 516 Longest Palindromic Subsequence (ends equal → shrink both).

## Edge cases

- All characters equal (1), all different (n).
- Nested equal letters (`aabbaa`: the outer run first, the inner on top).
- A single character.

## Related problems

- 546 Remove Boxes, 312 Burst Balloons, 1591 Strange Printer II, 516.
