## The task

A target has sections worth 0 to 11 points. Alice has already shot her arrows. Bob shoots `numArrows` arrows; he wins
section `k` (and its `k` points) if he has strictly more arrows there than Alice. Return any way for Bob to place all his
arrows that gives him the most points.

## Background

**Bob either wins a section or puts nothing there.** Winning section `k` costs exactly `alice[k] + 1` arrows; more is a
waste. So Bob only chooses **which** sections to win: 2¹² = 4,096 choices. Try them all and keep the best one that he can
afford.

**Leftover arrows** must still be shot; put them into section 0 (worth nothing).

**Checking.** Any split with the best score is accepted.

## Approaches

### 1. Bob wins a section by shooting one more arrow than Alice there; try every set of sections to win (2^12); keep the best affordable one and put the leftover arrows in section 0

**Complexity.** O(2¹² · 12).

<!-- code: choose_sections -->

## The general form

*Few yes/no choices with a budget: try every subset (or a 0/1 knapsack).*

- 2212 Maximum Points in an Archery Competition.
- 416 Partition Equal Subset Sum.

## Edge cases

- Arrows left over.

## Related problems

- 416.
