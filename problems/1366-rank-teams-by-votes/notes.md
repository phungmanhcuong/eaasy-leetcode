## The task

Every voter ranks all teams. Teams are ordered by how many **first-place** votes they got; ties are broken by
second-place votes, then third, and so on; if still tied, alphabetically. Return the final order as a string.

## Background

**Build a table of votes per position.** For each team, count how many voters put it first, second, third,
…: a list of numbers per team.

**Sort the teams by those lists.** Comparing two lists position by position is exactly the tie-breaking
rule: the first position where they differ decides, and the team with **more** votes there goes first. If
the lists are identical, use the team letter.

In Python, negate the counts so a normal ascending sort puts larger counts first.

**Related "sort by several keys" problems:** 1333, 937, 1636.

## Approaches

### 1. For each team count its votes at every rank; sort teams by those counts (more first, rank by rank), then by letter

**Complexity.** O(votes · teams + teams² log teams).

<!-- code: rank_vectors -->

## The general form

*Sort by a list of keys compared in order (lexicographic comparison of vectors).*

- 1366 Rank Teams by Votes.
- 1333 Filter Restaurants by Vegan-Friendly, Price and Distance.
- 937 Reorder Data in Log Files.

## Edge cases

- One voter (their ranking).
- Complete ties (alphabetical).
- One team.

## Related problems

- 1333, 937.
