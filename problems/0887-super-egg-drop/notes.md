## The task

With `k` identical eggs and a building of `n` floors, there is a floor `f` (0 ≤ f ≤ n) such that an egg breaks
when dropped from any floor above `f` and survives otherwise. A surviving egg can be reused. Return the
minimum number of drops that **guarantees** finding `f`.

## Background

**The direct DP.** `drops(k, n)` = fewest moves for `k` eggs and `n` floors. Dropping from floor `x`:

```text
breaks   → f is below x:  drops(k − 1, x − 1)
survives → f is x or above: drops(k, n − x)
drops(k, n) = 1 + min over x of  max( drops(k − 1, x − 1),  drops(k, n − x) )
```

The `max` is the worst case, the `min` our choice. Trying every `x` costs O(k·n²): too slow for n = 10⁴.

**Speed-up 1: binary search on x.** As `x` grows, the "breaks" term increases and the "survives" term
decreases: the best `x` is where the two cross. Find it by binary search: O(k·n·log n).

**Speed-up 2: turn the question around.** Instead of *"how many moves for n floors?"* ask
*"how many floors can be handled with m moves and k eggs?"* Call it `F(m, k)`. One drop splits the building:

```text
F(m, k) = F(m − 1, k − 1)   floors below, handled if the egg breaks
        + 1                 the floor of the drop
        + F(m − 1, k)       floors above, handled if it survives
```

The answer is the smallest `m` with `F(m, k) ≥ n`. One array over the eggs, updated once per move (in
decreasing egg order): O(k · answer) = O(k log n) when eggs are plentiful, at worst O(k · n) for one egg.

**Inverting the DP** (swap the roles of the answer and a parameter) works because `F` grows very fast:
`F(m, k) = Σ_{i=1..k} C(m, i)`. With one egg `F = m` (linear scan), with unlimited eggs `F = 2^m − 1` (binary
search): the two familiar extremes.

**Two eggs, 100 floors → 14** is the classic interview instance: `14·15/2 = 105 ≥ 100`.

## Approaches

### 1. Count how many floors m moves and k eggs can distinguish; increase m until it reaches n

**Complexity.** O(k · answer) time, O(k) space.

**Choose it when** asked this question.

<!-- code: floors_by_moves_and_eggs -->

### 2. The classical DP over (eggs, floors) with a binary search for the best floor to drop from

**Complexity.** O(k·n·log n) time, O(k·n) space.

**Choose it when** deriving the solution from the natural state.

<!-- code: dp_binary_search_split -->

## The general form

*Minimax search problems: DP on the worst case; often easier after exchanging the answer with a parameter.*

- 887 Super Egg Drop, 1884 Egg Drop With 2 Eggs and N Floors.
- 375 Guess Number Higher or Lower II (minimise the worst-case cost).
- 843 Guess the Word (choose the query with the smallest worst group).
- 410 Split Array Largest Sum (binary search on the answer instead of a DP over it).
- 1552, 875 (monotone feasibility).

## Edge cases

- One egg (linear: `n` moves).
- One floor (one move).
- More eggs than `log₂ n` (binary search: ⌈log₂(n + 1)⌉ moves).
- Large `n` with two eggs (about √(2n)).

## Related problems

- 1884 Egg Drop With 2 Eggs and N Floors, 375 Guess Number Higher or Lower II, 704 Binary Search.
