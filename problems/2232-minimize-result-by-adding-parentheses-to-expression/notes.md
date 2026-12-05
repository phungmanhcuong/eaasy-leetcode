## The task

An expression looks like `"247+38"`. Add one pair of brackets so that `(` is before the `+` and `)` is after it, with at
least one digit inside on each side. A number directly next to a bracket is multiplied. Return the placement with the
smallest value (any one if several).

## Background

**Few places to try.** The `(` can go before any digit of the left number, and the `)` after any digit of the right
number. Each number has at most 5 digits, so there are at most 25 placements.

**The value** is `a · (b + c) · d`: `a` is the part of the left number outside the bracket, `b` the part inside, and so
on. An empty `a` or `d` counts as 1.

**Checking.** Any placement with the smallest value is accepted.

## Approaches

### 1. The '(' goes somewhere in the left number and the ')' somewhere in the right number; try every pair of places; the value is a * (b + c) * d, where an empty a or d counts as 1

**Complexity.** O(len²).

<!-- code: try_bracket_places -->

## The general form

*Few ways to split: try every split and evaluate.*

- 2232 Minimize Result by Adding Parentheses to Expression.
- 241 Different Ways to Add Parentheses.

## Edge cases

- Brackets around the whole expression.

## Related problems

- 241.
