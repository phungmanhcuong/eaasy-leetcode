## The task

Athletes have distinct scores. Return, for each athlete **in input order**, the rank as a string: the top three
get `"Gold Medal"`, `"Silver Medal"`, `"Bronze Medal"`, the others their position (`"4"`, `"5"`, …).

## Background

**Rank needs sorting; the answer needs the original positions.** Sorting the scores themselves loses track of
who had which score. The standard device is to **sort indices instead of values** (an *argsort*): produce the
list of athlete indices ordered by score, then walk it and write rank `r` at position `order[r]` of the result.

```text
score  = [10, 3, 8, 9, 4]
order  = [0, 3, 2, 4, 1]        (indices from best to worst)
result[0] = Gold, result[3] = Silver, result[2] = Bronze, result[4] = "4", result[1] = "5"
```

Equivalent formulations: sort pairs `(score, index)`; or build a map from score to rank from a sorted copy
(scores are distinct) and look each score up; or pop `(score, index)` pairs from a max-heap.

**With a bounded score range** (here up to 10⁶), a counting array indexed by score gives the order in O(n +
maxScore) without comparison sorting.

The "sort indices, answer in input order" device recurs constantly: problems 1 (two-sum by sorting), 315, 436,
1331 (Rank Transform of an Array), 1365.

## Approaches

### 1. Sort the athletes' indices by score and write each one's rank at its index

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: sort_indices -->

### 2. Pop the scores from a max-heap in rank order

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** only the top few ranks are needed (then stop after k pops: O(n + k log n)).

<!-- code: max_heap -->

## The general form

*Rank elements and report in input order:*

- 506 Relative Ranks (distinct scores, special names for the top three).
- 1331 Rank Transform of an Array (ties share a rank: rank by distinct sorted values).
- 1365 How Many Numbers Are Smaller Than the Current Number (rank = count of smaller values).
- 2418 Sort the People (sort one array by another).
- 315 Count of Smaller Numbers After Self (rank among later elements only).

## Edge cases

- Fewer than three athletes (only some medals are awarded).
- Ranks with two digits.
- A score of 0.

## Related problems

- 1331 Rank Transform of an Array, 1365, 2418 Sort the People, 215 Kth Largest Element in an Array.
