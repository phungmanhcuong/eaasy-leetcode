## The task

With 2 eggs and `n` floors, find the fewest drops that always tell you the highest floor from which an egg does
not break.

## Background

**With `k` drops allowed, how many floors can we handle?** Drop the first egg from floor `k`. If it breaks, test
floors 1 to `k − 1` one by one with the second egg (`k − 1` more drops: `k` in total). If it does not break, we
have `k − 1` drops left, so the next drop goes `k − 1` floors higher, and so on. So `k` drops cover
`k + (k − 1) + … + 1 = k(k + 1)/2` floors.

The answer is the smallest `k` with `k(k + 1)/2 ≥ n`.

**The general version** (more eggs) is [problem 887](../0887-super-egg-drop/README.md).

## Approaches

### 1. With k drops, the first egg can test floors k, k + (k - 1), ...; this covers k(k + 1)/2 floors; return the smallest k that covers n

**Complexity.** O(√n).

<!-- code: triangular -->

## The general form

See [problem 887](../0887-super-egg-drop/README.md): ask "how many floors can k drops handle?" instead.

- 1884 Egg Drop With 2 Eggs and N Floors.
- 887 Super Egg Drop.

## Edge cases

- One floor.

## Related problems

- 887.
