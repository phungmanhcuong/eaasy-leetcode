## The task

Start with an `n × n` matrix of zeros. Each query sets a whole row or a whole column to a value. Return the sum of the matrix
after all queries.

## Background

**Only the last write to a cell matters.** Go through the queries **backwards**. A row query then only "owns" the cells in
columns that no later query has written. So keep which rows and columns are already taken, and how many are still free.

- A row written backwards adds `value × (free columns)`, then that row is taken.
- A column adds `value × (free rows)`.
- A row or column that is already taken adds nothing (a later query overwrote it).

## Approaches

### 1. Only the last write to each cell counts; go through the queries backwards, and let each row or column fill only the cells not yet claimed by later queries (count the claimed columns or rows)

**Complexity.** O(q).

<!-- code: reverse_queries -->

## The general form

*Overwrites where the last one wins: process them in reverse and skip what is already decided.*

- 2718 Sum of Matrix After Queries.
- 2382 Maximum Segment Sum After Removals.

## Edge cases

- The same row written twice (only the last counts).

## Related problems

- 2382.
