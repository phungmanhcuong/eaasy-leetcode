## The task

Add as few coins as possible so that every amount from 1 to `target` can be paid with some of the coins (each coin used at most
once).

## Background

**Keep the reachable range.** Say every amount from 1 to `reach` can be paid. A new coin `c ≤ reach + 1` extends this to
`reach + c`: old sums plus `c` cover the new amounts with no gap.

**When the next coin is too big,** amount `reach + 1` is missing. We must add a coin of at most `reach + 1`, and the biggest such
coin (`reach + 1` itself) helps the most: the range doubles.

## Approaches

### 1. Sort the coins; if every sum 1..reach can be made, a coin up to reach + 1 extends that to reach + coin; when the next coin is too big, add the coin reach + 1 (the biggest useful one)

**Complexity.** O(n log n + log target).

<!-- code: grow_reach -->

## The general form

See [problem 330](../0330-patching-array/README.md): "make every amount up to X": grow the reachable range, patch it with
`reach + 1`.

- 2952 Minimum Number of Coins to be Added.
- 330 Patching Array.

## Edge cases

- Coins already cover everything (0).

## Related problems

- 330.
