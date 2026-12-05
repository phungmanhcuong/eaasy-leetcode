## The task

Pick a non-empty subsequence whose *alternating sum* (first − second + third − …) equals `k` and whose product is at most `limit`. Return the
largest such product, or −1.

## Background

**What a subsequence needs to remember.** To add the next number, we need the alternating sum so far and whether the length so far is even or
odd (that decides `+` or `−`). To check the rule, we need the product.

**Keep all reachable states.** Go through the numbers. For each `(sum, parity)` keep the set of reachable products. Numbers are at most 12 and the
product stays at most `limit`, so there are few different products.

**Products over the limit.** They cannot be thrown away: a later 0 turns them into 0, which may be a valid answer. So keep them as a single
"too big" marker.

## Approaches

### 1. Go through the numbers keeping every reachable (alternating sum, length parity) together with the products reachable for it; products above the limit are kept as one 'too big' marker, because a later 0 can still bring them back to 0

**Complexity.** O(n · S · P), with `S` sums and `P` distinct products.

<!-- code: reachable_states -->

## The general form

*Subsequence questions with several running values: keep the set of reachable states, and merge states that behave the same.*

- 3509 Maximum Product of Subsequences With an Alternating Sum Equal to K.
- 494 Target Sum.

## Edge cases

- A 0 after a product that went over the limit.
- No valid subsequence (−1).

## Related problems

- 494.
