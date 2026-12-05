## The task

A monkey sits on each vertex of a regular polygon with `n` vertices. Each monkey moves to one of its two neighbouring
vertices at the same time. Count the ways in which at least one collision happens (two monkeys on one vertex, or crossing
on an edge), modulo 10⁹ + 7.

## Background

**Count the opposite.** There are `2ⁿ` ways in total. The only ways with **no** collision are "everyone moves clockwise" and
"everyone moves counterclockwise". So the answer is `2ⁿ − 2`, computed with fast powering.

## Approaches

### 1. Each monkey moves to one of two neighbours, 2^n ways in total; no collision happens only if all go clockwise or all go counterclockwise; answer 2^n - 2 mod 10^9 + 7

**Complexity.** O(log n).

<!-- code: all_minus_two -->

## The general form

*Count bad outcomes when the good ones are few: total minus good.*

- 2550 Count Collisions of Monkeys on a Polygon.
- 50 Pow(x, n).

## Edge cases

- Very large `n` (fast power).

## Related problems

- 50.
