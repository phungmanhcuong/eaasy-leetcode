## The task

A board of `m × n` can be cut straight across (all the way through, horizontally or vertically) as often as you like.
Pieces of certain sizes can be sold for given prices (no rotating). Return the most money possible.

## Background

**Only the size of a piece matters, not where it came from.** So define `best[h][w]` = the most money for an `h × w`
piece. Either sell it whole, or make one first cut, which splits it into two smaller pieces, each sold in the best way.

**Only half the cuts are needed:** cutting at `a` or at `h − a` gives the same two pieces.

## Approaches

### 1. best[h][w] = most money for an h x w piece: sell it as is (if there is a price), or cut it once horizontally or vertically and add the best of the two parts

**Complexity.** O(m · n · (m + n)).

<!-- code: best_per_size -->

## The general form

See [problem 343](../0343-integer-break/README.md): cutting problems: the best value of a size = sell whole, or the best
first cut.

- 2312 Selling Pieces of Wood.
- 343 Integer Break.

## Edge cases

- No price fits any piece (0).

## Related problems

- 343.
