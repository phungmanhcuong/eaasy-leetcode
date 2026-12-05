## The task

There are `n` courses (at most 15) with prerequisites. Each semester you can take at most `k` courses, and
only courses whose prerequisites you finished in **earlier** semesters. Return the fewest semesters needed to
take them all.

## Background

**Greedy rules do not work.** "Take the courses with the most courses depending on them" or "take the ones
that start the longest chains" both fail on some inputs. With only 15 courses, we can afford to try
everything.

**State = which courses are done.** A bitmask of 15 bits: 32,768 states. From a state, the *ready* courses
are the ones not taken whose prerequisites are all in the mask. In one semester, pick a subset of the ready
courses of size at most `k`.

**Two facts cut the work down.**

- If at most `k` courses are ready, take them all: taking more never hurts.
- If more than `k` are ready, take exactly `k`: a full semester is never worse than a partly empty one.

**Going through all subsets of `ready`** uses the trick `pick = (pick − 1) & ready`, which visits every
subset once. Over all states this is at most 3ⁿ steps (about 14 million for `n = 15`).

**Since every move adds courses, the mask only grows.** So processing masks in increasing numeric order
handles every state after all the states that lead to it.

**Related bitmask DPs:** 1434, 847, 1986.

## Approaches

### 1. State = set of courses already taken; each semester take any subset (at most k) of the courses whose prerequisites are done; BFS by semesters

**Complexity.** O(3ⁿ) in the worst case, O(2ⁿ) space.

<!-- code: mask_dp_subsets -->

## The general form

*Scheduling with prerequisites and a per-step limit on a small set: bitmask DP over "already done".*

- 1494 Parallel Courses II.
- 1136 Parallel Courses (no limit: BFS by levels).
- 1434 Number of Ways to Wear Different Hats to Each Other.

## Edge cases

- No prerequisites (`ceil(n / k)`).
- A long chain (one course per semester).
- Inputs where taking the "most ready" courses first is wrong.

## Related problems

- 1136, 1434.
