## The task

A 2-row grid has points. Robot 1 walks from the top-left to the bottom-right (only right or down) and collects
every point on its path, setting those cells to 0. Then robot 2 does the same. Robot 1 wants to **minimise**
robot 2's points; robot 2 maximises them. Return robot 2's points.

## Background

**Robot 1 only chooses where to go down.** If it turns at column `i`, it clears the top row up to `i` and the bottom
row from `i` on. What is left: the top row **after** `i`, and the bottom row **before** `i`. Robot 2 can only collect
one of those (it also goes down once), so it takes the larger.

**Try every turning column** with running sums, and keep the smallest "larger leftover".

**Why not just make robot 1 collect the most?** Taking the most points for itself is not the same as leaving the
least for robot 2 (example 1).

## Approaches

### 1. The first robot goes down at some column i; the second robot then gets either the top row after i or the bottom row before i; try every i and keep the smallest of those maxima

**Complexity.** O(n).

<!-- code: best_turning_column -->

## The general form

*Two-row paths: a path is fixed by one turning point; prefix and suffix sums price each choice.*

- 2017 Grid Game.
- 1423 Maximum Points You Can Obtain from Cards.

## Edge cases

- One column (robot 2 gets 0).

## Related problems

- 1423.
