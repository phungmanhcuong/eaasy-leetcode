## The task

Return the smallest number of perfect squares (1, 4, 9, 16, …) that add up to `n`.

## Background

**Greedy fails.** Taking the largest square that fits gives `12 = 9 + 1 + 1 + 1` (four squares) while
`12 = 4 + 4 + 4` uses three. As with coin systems in general (problem 12 discussed when greedy is safe), the
right choice cannot be made locally.

**It is coin change with square coins.** "Fewest items from an unlimited supply that add up to a total" is the
**unbounded knapsack** / coin change DP (322):

```text
best[0] = 0
best[x] = 1 + min over squares s ≤ x of  best[x − s]          (the last coin used is s)
```

There are √x squares up to x, so the table costs O(n·√n).

**The same problem as a shortest path.** Make every number 0 … n a node, with an edge from `x` to `x − s` for
each square `s`. The fewest squares is the fewest edges from `n` to 0: **breadth-first search**. BFS explores
only the remainders actually reachable and stops as soon as 0 appears, and the answer is known to be at most 4,
so it goes at most four levels deep. Seeing a DP over amounts as a shortest path in a graph of states, and vice
versa, is a view worth having (problem 127 used BFS on words for the same reason).

**Number theory closes the problem.** Two classical theorems:

- **Lagrange's four-square theorem:** every positive integer is a sum of at most four squares.
- **Legendre's three-square theorem:** a number needs four squares **exactly when** it has the form
  `4ᵃ(8b + 7)`.

So the answer is 1 if `n` is a square; else 2 if `n − a²` is a square for some `a`; else 4 if `n` has
Legendre's form; else 3. That is O(√n) time and no table. It is not something to derive in an interview, but
knowing that the answer is bounded by 4 is a strong sanity check for the other two methods.

## Approaches

### 1. Fewest squares for every amount up to n (coin change with square coins)

**Complexity.** O(n·√n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: dp -->

### 2. Breadth-first search over remainders

**Complexity.** Worst case O(n·√n); in practice a small part of that, since the search is at most four levels
deep.

**Choose it when** you want the shortest-path view.

<!-- code: bfs -->

### 3. Lagrange and Legendre: the answer is 1, 2, 3 or 4, decided by tests

**Complexity.** O(√n) time, O(1) space.

**Choose it when** you know the theorems; it is the fastest by far.

> [!NOTE]
> `Math.sqrt` works in floating point; the helper corrects its result by at most one step in each direction so
> that the test for a perfect square is exact.

<!-- code: four_square_theorem -->

## The general form

*Reach a total with the fewest items from an unlimited supply:* unbounded knapsack, or BFS over amounts.

| Problem | Items |
|---|---|
| 279 Perfect Squares | squares |
| 322 Coin Change | given coins (may be impossible: return −1) |
| 518 Coin Change II, 377 Combination Sum IV | count the ways instead (combinations / ordered sequences) |
| 983 Minimum Cost For Tickets | passes of several durations |
| 1449 Form Largest Integer With Digits That Add up to Target | maximise the count, then the value |
| 2400 / 754-style reachability | BFS when the states are positions |

## Edge cases

- Perfect squares (1).
- Numbers of the form `4ᵃ(8b + 7)`: 7, 15, 23, 28, … (4).
- Inputs where the largest square is not part of the best sum (12, 18).

## Related problems

- 322 Coin Change, 518 Coin Change II, 204 Count Primes, 127 Word Ladder.
