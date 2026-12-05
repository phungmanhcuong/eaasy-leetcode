## The task

A *wiggle sequence* is one whose successive differences strictly alternate between positive and negative (a
sequence of one element, or of two different elements, counts). Return the length of the longest wiggle
**subsequence** of an array. The follow-up asks for O(n).

## Background

**The picture: count the turning points.** Plot the array. It consists of rising and falling runs. Within a
rising run only its top can usefully be kept (anything lower gives the next fall less room), and within a
falling run only its bottom. So the best subsequence is: the first element, then every **local extremum** (peak
or valley), ending with the last element of the final run. Its length is "number of direction changes + 2"
(for an array with at least two distinct neighbouring values).

**The state-machine form of the same greedy.** Keep two numbers:

- `up`: the longest wiggle subsequence seen so far whose last step is a **rise**;
- `down`: the same with a last step that is a **fall**.

For each neighbouring pair:

```text
rise  (cur > prev):   up   = down + 1        (a rise can only follow a fall)
fall  (cur < prev):   down = up + 1
equal:                nothing changes
```

During a long rise `up` is set to `down + 1` again and again, and `down` does not change: the run counts once.
Plateaus (equal neighbours) are skipped automatically, which is where hand-written "count the sign changes"
loops usually go wrong.

**Why comparing only neighbours is enough.** The general DP compares every earlier `j` with `i`
(`up[i] = max(down[j]) + 1` over `j < i` with `nums[j] < nums[i]`), which is O(n²). The exchange argument above
shows that the best predecessor state is always carried along by the two running values, because replacing the
end of a sequence by a more extreme later element never hurts. That collapses the DP to two variables.

This is the "two states that feed each other" shape of the stock problems (122, 309) and of 1567, 152.

## Approaches

### 1. Two counters: longest wiggle ending with a rise and ending with a fall

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: up_down_counters -->

### 2. DP over pairs of indices

**Complexity.** O(n²) time, O(n) space.

**Choose it when** deriving the solution; it is the definition turned into loops and serves as the reference.

<!-- code: dp_quadratic -->

## The general form

*Longest subsequence that alternates between two modes:* one running value per mode.

- 376 Wiggle Subsequence (rise / fall).
- 978 Longest Turbulent Subarray (the contiguous version: reset instead of keep).
- 1911 Maximum Alternating Subsequence Sum (add / subtract).
- 122, 309, 714 stock problems (holding / not holding).
- 152 Maximum Product Subarray (largest / smallest product ending here).

## Edge cases

- All elements equal (length 1).
- Equal neighbours inside a run and at the start.
- A monotone array (length 2).
- One element.

## Related problems

- 978 Longest Turbulent Subarray, 324 Wiggle Sort II, 1911, 300 Longest Increasing Subsequence.
