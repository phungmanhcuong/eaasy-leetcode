## The task

Find two integers whose product is `num + 1` or `num + 2` and whose difference is as small as possible.
Return them in any order.

## Background

**The closest factor pair sits around the square root.** For a product `x = a · b` with `a ≤ b`, the
difference `b − a` is smallest when `a` is as large as possible without passing `√x`. So walk down from
`⌊√x⌋` and stop at the first divisor.

Do this for both `num + 1` and `num + 2`, and keep the closer pair.

**Cost.** At most `√(10⁹) ≈ 31,623` steps per number.

**Related:** 492 (construct the rectangle: the same search), 279, 633.

## Approaches

### 1. For num + 1 and num + 2, walk down from the square root to the first divisor; keep the closer pair

**Complexity.** O(√num).

<!-- code: from_square_root_down -->

## The general form

*Closest factor pair: search downward from the square root.*

- 1362 Closest Divisors.
- 492 Construct the Rectangle.

## Edge cases

- Small numbers (`num = 1`: `[1, 2]`).
- `num + 1` prime (only `1 × (num + 1)`).

## Related problems

- 492.
