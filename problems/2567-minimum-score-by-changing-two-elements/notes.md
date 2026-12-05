## The task

The *low score* is the smallest difference between two numbers; the *high score* is the largest. You may change two
numbers to any values. Minimise low score + high score.

## Background

**The low score can always be 0:** set a changed number equal to some other number.

**The high score** is then the spread of the numbers you did not change (the changed ones copy values inside that range).
To shrink the spread, change numbers at the ends. After sorting, the options are: the two smallest, the two largest, or
one of each.

## Approaches

### 1. Changing two numbers lets them copy others, so the low score becomes 0 and the high score is the spread of what remains; sort and try removing the two smallest, the two largest, or one of each

**Complexity.** O(n log n).

<!-- code: three_options -->

## The general form

*Change k items to shrink a range: try every way of taking k items from the two ends.*

- 2567 Minimum Score by Changing Two Elements.
- 1509 Minimum Difference Between Largest and Smallest Value in Three Moves.

## Edge cases

- Three numbers (0).

## Related problems

- 1509.
