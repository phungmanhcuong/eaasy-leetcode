## The task

Repeatedly cut a non-empty prefix off `nums` and write down its MEX (the smallest non-negative integer missing from it), until `nums` is empty.
Return the largest possible list of MEX values (compared like words in a dictionary; a longer list wins a tie).

## Background

**First value: as big as possible.** A longer prefix never has a smaller MEX, so the best first value is the MEX of everything left.

**Then leave as much as possible.** Among prefixes with that MEX, take the shortest. Whatever comes after it is then as long as possible, which can
only help the rest of the list.

**Doing it fast.** The MEX of every suffix comes from one pass from the right. For each piece, scan forward until all of `0 .. target − 1` have been
seen. If the target is 0, take one number at a time (each gives 0, and a longer list is better).

## Approaches

### 1. The best first value is the MEX of everything that is left; take the shortest prefix that already reaches it, so more is left for later; suffix MEX values computed from the right tell the target at every step

**Complexity.** O(n).

<!-- code: shortest_prefix_with_max_mex -->

## The general form

*Largest sequence of piece values: make the first piece as good as possible, then as short as possible.*

- 3948 Lexicographically Maximum MEX Array.
- 769 Max Chunks To Make Sorted.

## Edge cases

- No 0 at all (every piece gives 0, so take one number each time).

## Related problems

- 769, 2598.
