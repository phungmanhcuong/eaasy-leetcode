## The task

A car starts at position 0 with speed +1. Instruction `A` moves it by its speed and then doubles the speed;
`R` sets the speed to −1 if it was positive and +1 otherwise (the position does not change). Return the length
of the shortest instruction sequence that reaches `target`.

## Background

**What a run of accelerations does.** `k` consecutive `A`s from speed ±1 cover `1 + 2 + … + 2^(k−1) = 2ᵏ − 1`.
So positions of the form `2ᵏ − 1` are reached with exactly `k` instructions and nothing better exists.

**Model 1: BFS over (position, speed).** The state space is a graph with two moves per state; BFS gives the
shortest sequence. Two prunings keep it finite: positions outside `(0, 2·target)` are never needed, and the
speed is always ±2ʲ. About `T · log T` states: fine for moderate targets, slow in Python for 10⁴.

**Model 2: DP over the target alone.** Let `dp[t]` be the shortest sequence to reach distance `t` ahead,
starting with speed 1 **in the direction of travel**. Let `k` be the number of bits of `t`
(`2^(k−1) ≤ t < 2ᵏ`). If `t = 2ᵏ − 1` the answer is `k`. Otherwise an optimal plan starts in one of two ways:

- **Overshoot.** `k` accelerations to `2ᵏ − 1` (past the target), `R`, and then the remaining distance
  `2ᵏ − 1 − t` is a smaller instance in the opposite direction:

```text
k + 1 + dp[2ᵏ − 1 − t]
```

- **Undershoot.** `k − 1` accelerations to `2^(k−1) − 1`, `R`, then `j` accelerations **backwards**
  (`0 ≤ j < k − 1`), `R` again, and the rest forwards:

```text
(k − 1) + 1 + j + 1 + dp[t − (2^(k−1) − 1) + (2ʲ − 1)]
```

Both refer to strictly smaller distances, so the table fills in increasing `t`: O(T log T).

*Why these are the only candidates:* accelerating beyond the first power of two past the target, or reversing
before `2^(k−1) − 1`, can be rearranged into one of the two forms without lengthening the sequence (the
standard argument for this problem; the BFS serves as the check on small targets).

**Seeing the structure.** Problems with doubling moves usually decompose by the **highest bit** of the target
(397 integer replacement, 991 broken calculator, 1553). The DP is that idea with the possibility of going back.

## Approaches

### 1. DP over positions: drive past the target and come back, or stop short, reverse a little, and continue

**Complexity.** O(T log T) time, O(T) space.

**Choose it when** asked this question.

<!-- code: dp_by_position -->

### 2. Breadth-first search over (position, speed) states within a bounded range

**Complexity.** O(T log T) states. It was marked slow for the largest input in Python, but LeetCode accepts it.

**Choose it when** the model is to be trusted before the insight; it validates the DP.

**On LeetCode.** Accepted in both languages: 245 ms in Java, 307 ms in Python.

<!-- code: bfs_position_speed -->

## The general form

*Shortest sequence of operations with doubling: decompose around powers of two, or BFS over states.*

- 818 Race Car.
- 397 Integer Replacement, 991 Broken Calculator (halve when possible).
- 1553 Minimum Number of Days to Eat N Oranges (memo on n / 2 and n / 3).
- 754 Reach a Number (steps of growing size; parity).
- 752 Open the Lock, 773 Sliding Puzzle (plain BFS over states).

## Edge cases

- Targets of the form `2ᵏ − 1` (no reversal).
- Targets just above such a number (undershoot wins) and just below the next one (overshoot wins).
- `target = 2` (needs `AARA`: overshoot to 3, come back 1).

## Related problems

- 397 Integer Replacement, 991 Broken Calculator, 754 Reach a Number, 752.
