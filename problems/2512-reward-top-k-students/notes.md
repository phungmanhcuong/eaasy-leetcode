## The task

Each report about a student earns 3 points per positive word and loses 1 point per negative word. Return the ids of the top
`k` students, ranked by points (highest first), then by id (smallest first).

## Background

**Score each report** using sets of positive and negative words, then **sort** by (points down, id up) and take the first
`k`.

## Approaches

### 1. Put the positive and negative words in sets; each report scores +3 per positive word and -1 per negative word; sort students by score (high first), then id (small first), and take k

**Complexity.** O(total words + n log n).

<!-- code: score_and_sort -->

## The general form

*Rank by a score with a tie-break: compute the score, sort by (score, tie-break).*

- 2512 Reward Top K Students.
- 1636 Sort Array by Increasing Frequency.

## Edge cases

- Equal points (the smaller id first).

## Related problems

- 1636.
