## The task

From index `i` you may step to `i − 1` or `i + 1`, or, if `nums[i]` is a prime `p`, jump to any index `j` with `nums[j]` divisible by `p`. Each move
counts as one. Return the fewest moves from index 0 to the last index.

## Background

**BFS** finds the fewest moves.

**Teleports only once per prime.** The first time BFS reaches some index holding prime `p`, it is as early as any of them. Jumping from there reaches
every target as early as possible, so later uses of `p` can never help. Mark `p` as used.

**Who does `p` divide?** Factor every number with a smallest-prime-factor table, and list the indexes under each of their prime factors.

## Approaches

### 1. BFS over indexes with steps to i - 1 and i + 1; from a prime value p you may also jump to every index whose value p divides; do that only the first time p is used (later uses cannot be shorter), using lists of indexes per prime factor

**Complexity.** O(n log V + V).

<!-- code: bfs_by_prime -->

## The general form

*BFS with group teleports: use each group's teleport only once.*

- 3629 Minimum Jumps to Reach End via Prime Teleportation.
- 1345 Jump Game IV.

## Edge cases

- A single number (0).

## Related problems

- 1345.
