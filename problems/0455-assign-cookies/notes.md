## The task

Child `i` is content with a cookie of size at least `g[i]`; each child gets at most one cookie and each cookie
goes to at most one child. Return the maximum number of content children.

## Background

A **matching** problem with a threshold structure: a cookie of size `s` can serve every child with greed `≤ s`.
For such "bigger is always at least as good" compatibility, a greedy on sorted data is optimal, and no general
matching algorithm is needed.

**Rule A: the smallest sufficient cookie for the least greedy child.** Sort both. Walk through the cookies from
small to large: if the current cookie satisfies the least greedy unsatisfied child, give it; otherwise the
cookie is useless (too small for this child and for all greedier ones) and is skipped.

*Exchange argument.* In any optimal assignment, if the least greedy child gets a larger cookie than necessary,
swap it for the smallest sufficient one: the larger cookie is freed for someone who may need it, and nobody
becomes unhappy. So spending as little as possible on the easiest child is never wrong.

**Rule B, the mirror image:** give the **largest cookie to the greediest child it can satisfy**; if even the
largest cookie is too small for the greediest child, that child cannot be served at all. Same result, scanning
from the other end.

**What does not work** is pairing without sorting, or giving the largest cookie to the least greedy child
(wasting capacity).

Both run two pointers over the sorted arrays: O(n log n + m log m) for the sorts.

## Approaches

### 1. Sort both; give the least greedy child the smallest cookie that satisfies it

**Complexity.** Sorting dominates; the scan is linear.

**Choose it when** asked this question.

<!-- code: smallest_cookie_first -->

### 2. Sort both; give the largest cookie to the greediest child it can satisfy

**Complexity.** The same.

**Choose it when** showing that the greedy can run from either end.

<!-- code: largest_cookie_first -->

## The general form

*Match two sorted sequences under a "≥ threshold" compatibility:* two pointers, never backtrack.

- 455 Assign Cookies.
- 881 Boats to Save People (pair the lightest with the heaviest if they fit).
- 826 Most Profit Assigning Work, 2410 Maximum Matching of Players With Trainers.
- 870 Advantage Shuffle (beat the opponent's smallest card that can be beaten).
- 1433 Check If a String Can Break Another String (sorted domination).

## Edge cases

- No cookies, or all cookies too small.
- More cookies than children, and the reverse.
- Equal greed values competing for one cookie.

## Related problems

- 881 Boats to Save People, 870 Advantage Shuffle, 2410, 135 Candy.
