## The task

Given a list of required skills (at most 16) and the skills of each person (at most 60 people), return the
indices of a **smallest team** whose members together have every required skill. Any smallest team is
accepted.

## Background

**This is set cover**, NP-hard in general. The small number of skills is the handle: there are only
`2¹⁶ = 65,536` possible sets of covered skills.

**DP over covered-skill sets.** Encode a person's skills as a bit mask. Let `team[mask]` be a smallest team
whose combined skills are exactly `mask`. Adding person `p` to a team for `mask` gives a team for
`mask | skills(p)`:

```text
team[0] = ∅
for each person p:
    for each known mask:
        nxt = mask | skills(p)
        if team[nxt] is unknown or larger than team[mask] + 1:  team[nxt] = team[mask] ∪ {p}
```

The answer is `team[all skills]`.

**Why processing people one at a time is correct.** This is a 0/1 knapsack over people; since `OR` is
idempotent, using a person twice never helps, so no special care about reuse is needed for correctness
(only a snapshot of the keys while iterating, in the Python version).

**Storing the team.** A team of at most 60 people fits in a 64-bit integer (Java: `long` with `bitCount`
for its size); or keep, per mask, the size plus a back-pointer (previous mask, person) and reconstruct.

**Greedy fails.** "Always add the person covering the most missing skills" is the classical
`ln n`-approximation for set cover, not exact (case 7).

**Same shape.** 943 / 847 (DP over visited sets), 691 (stickers to spell word: masks of covered letters),
1494 (parallel courses II), 1986 (work sessions).

## Approaches

### 1. DP over the set of covered skills: for every reachable set keep a smallest team that covers it

**Complexity.** O(people · 2^skills) time, O(2^skills) space.

<!-- code: dp_over_skill_masks -->

## The general form

*Cover a small universe with as few items as possible: DP over subsets of the universe.*

- 1125 Smallest Sufficient Team (skills).
- 691 Stickers to Spell Word (letters of the target).
- 1986 Minimum Number of Work Sessions to Finish the Tasks.
- 1494 Parallel Courses II.
- 2305 Fair Distribution of Cookies.

## Edge cases

- One person with all skills.
- People without any skill (ignored).
- Everyone needed.
- Several smallest teams (any is accepted).

## Related problems

- 691 Stickers to Spell Word, 847, 78 Subsets.
