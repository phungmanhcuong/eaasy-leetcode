## The task

`numWays[i]` is the number of ways to make the amount `i + 1` from some unknown set of coin values (each usable any number of times). Find that set
of coins (sorted), or return an empty list if no set fits.

## Background

**Work up from small amounts.** Coins smaller than `a` are already known when we reach amount `a`. Count the ways to make `a` with those coins.

- If the given count is one more, the missing way can only be "the coin `a` alone", so `a` is a coin. Add it to the counts.
- If it is equal, `a` is not a coin.
- Anything else is impossible.

## Approaches

### 1. Go through the amounts from small to large, keeping the coin-change counts for the coins found so far; if the given count is exactly one more than ours, that amount must be a coin (the extra way is the coin alone); if equal, it is not; anything else means no coin set fits

**Complexity.** O(n²).

<!-- code: add_coins_as_needed -->

## The general form

*Rebuild hidden inputs from DP results: run the DP forward and decide each unknown when it first matters.*

- 3592 Inverse Coin Change.
- 518 Coin Change II.

## Edge cases

- Counts that no coin set can produce (empty list).

## Related problems

- 518.
