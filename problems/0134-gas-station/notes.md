## The task

Gas stations stand on a circle. Station `i` gives `gas[i]`, and driving from it to the next station costs
`cost[i]`. Starting with an empty tank at some station, can the car complete one full circle? Return the starting
index (it is unique if it exists) or −1.

## Background

Let `gain[i] = gas[i] − cost[i]`. A start `s` works when every running sum of gains, going round from `s`, stays
≥ 0. Trying every start costs O(n²). Two facts bring it to one pass.

**Fact 1: the total decides whether an answer exists.** If the sum of all gains is negative, no start works:
the tank would end the circle below where it began. If the sum is ≥ 0, a valid start **always** exists (shown
below).

**Fact 2: a failed attempt rules out every station it passed.** Suppose a drive starting at `s` first runs dry
on the way out of station `i`. Could a station `k` between `s` and `i` be the answer? When the drive from `s`
reached `k`, its tank was ≥ 0 (it had not failed yet). Starting at `k` means arriving there with 0 instead, so
it has **no more** fuel at every later point and runs dry at `i` or earlier. Therefore the next candidate is
`i + 1`, and every station is examined once.

This is the same elimination as Kadane's algorithm (53): a running sum that has dropped below zero cannot help
anything that follows, so restart after it.

**Why the last candidate is right (the graph view).** Plot the running balance starting from station 0. It ends
at `total ≥ 0`. Let its **lowest point** occur just after station `m`. Start at `m + 1`: from there the balance
never drops below its starting level until the end of the array (it was the minimum), and after wrapping round,
the part before `m + 1` only brings it down to that same minimum level again, shifted up by `total ≥ 0`. So the
start after the minimum of the prefix sums always works. The greedy pass finds exactly this station.

## Approaches

### 1. One pass: restart after the station where the tank ran dry

**Complexity.** Time O(n), space O(1).

**Choose it when** asked this question.

<!-- code: greedy_reset -->

### 2. Start right after the lowest point of the running balance

**Complexity.** Time O(n), space O(1).

**Choose it when** you prefer an argument with a picture: the balance curve, its minimum, and a shift.

<!-- code: lowest_prefix -->

## The general form

*A circular sequence of gains; find a rotation whose prefix sums never go negative:* rotate to just after the
minimum prefix sum. The same statement appears as:

- 134 Gas Station.
- "Cyclic shifts of a bracket sequence that are balanced" and the cycle lemma in combinatorics: among the n
  rotations of a sequence with total 1, exactly one has all prefix sums positive.
- 918 Maximum Sum Circular Subarray, 503 Next Greater Element II: other problems where a circle is handled by
  one or two linear passes instead of n rotations.
- 2202 / 871 Minimum Number of Refueling Stops: a different greedy (take the largest tanks passed so far, with a
  heap) for a line instead of a circle.

## Edge cases

- Total gas less than total cost: −1.
- Total exactly equal: an answer exists.
- The answer is the last station (the loop ends with `start = n − 1`).
- A single station.

## Related problems

- 53 Maximum Subarray, 918 Maximum Sum Circular Subarray, 871 Minimum Number of Refueling Stops, 55 Jump Game.
