## The task

Each word has 2 letters, and the words are all different. A *shortest common supersequence* (SCS) is a shortest string that contains every
word as a subsequence. Return the letter counts of every SCS (each different count list once).

## Background

**Each letter appears once or twice.** Twice is always enough: put one copy at the very start and one at the very end, and every word using that
letter is satisfied.

**When is "once" enough?** Each word `ab` is a rule "`a` before `b`". If all letters used once can be put in an order that follows every rule
between them, the string works. That fails exactly when those rules form a cycle (a word like `aa` is a cycle on its own, so that letter must
be doubled).

**Try sets of doubled letters.** There are at most 16 letters, so try every set, from small to large. Check the rest for cycles by repeatedly
removing letters that have nothing left that must come before them. The first size that works gives all the answers.

## Approaches

### 1. Each letter appears once or twice in a shortest supersequence; a letter used twice can go first and last, so it meets every rule; the letters used once must have no cycle among the 'a before b' rules; try sets of doubled letters from small to large and keep all the smallest that work

**Complexity.** O(2^L · L²) for `L ≤ 16` letters.

<!-- code: doubled_letters -->

## The general form

*"Remove the fewest nodes so the rest has no cycle" on a tiny graph: try every subset and check with a topological sort.*

- 3435 Frequencies of Shortest Supersequences.
- 207 Course Schedule.

## Edge cases

- A word like `aa` (that letter must be doubled).
- No cycles at all (every letter once).

## Related problems

- 207.
