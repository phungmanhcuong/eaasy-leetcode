## The task

A binary watch shows the hour (0-11) with 4 LEDs and the minute (0-59) with 6 LEDs. Given the number of LEDs
that are on, return every time the watch could be showing, formatted `h:mm` (no leading zero for the hour, two
digits for the minute).

## Background

**The space of answers is tiny: enumerate it.** There are only 12 × 60 = 720 times. For each, count the 1 bits
of the hour and of the minute; keep the time if the total matches. No search, no pruning, nothing to get wrong.
When the output space is small and easy to enumerate, filtering it is usually better than constructing
solutions from the input.

**The constructive view: choose which LEDs are on.** There are C(10, k) ways to switch on `k` of the 10 LEDs.
A backtracking search picks the LEDs in increasing index order (so each set is produced once), accumulating the
hour and the minute, and abandons a branch as soon as the hour exceeds 11 or the minute exceeds 59. This is
the combinations pattern of problem 77 with a validity check.

Both arrive at the same list; the first inspects 720 candidates regardless of `k`, the second at most
C(10, 5) = 252 leaves.

**Details that fail tests.** Invalid displays must be rejected (hour 12-15, minute 60-63). The minute is always
two digits (`0:01`), the hour never has a leading zero. With 9 or 10 LEDs on no valid time exists (the largest
valid display is 11:59 = 3 + 5 bits = 8 LEDs).

## Approaches

### 1. Try all 12 * 60 times and keep those with the right number of 1 bits

**Complexity.** 720 checks: O(1).

**Choose it when** asked this question.

<!-- code: enumerate_times -->

### 2. Backtracking: choose which of the 10 LEDs are on

**Complexity.** At most C(10, k) leaves.

**Choose it when** the interviewer wants the combinatorial search.

<!-- code: choose_leds -->

## The general form

*Generate all objects with a given number of set bits / chosen items:*

- 401 Binary Watch (filter a tiny space by bit count).
- 77 Combinations, 78 Subsets (choose k of n).
- 338 Counting Bits, 191 Number of 1 Bits (the counting itself).
- 1286 Iterator for Combination, 784 Letter Case Permutation (masks as choices).
- Gosper's hack: iterate over all integers with exactly k bits set, in increasing order.

## Edge cases

- 0 LEDs (`0:00` only).
- More than 8 LEDs (no valid time).
- Minutes below 10 (zero padding).

## Related problems

- 77 Combinations, 191 Number of 1 Bits, 338 Counting Bits, 17 Letter Combinations of a Phone Number.
