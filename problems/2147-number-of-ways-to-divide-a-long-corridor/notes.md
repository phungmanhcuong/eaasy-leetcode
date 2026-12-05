## The task

A corridor has seats `S` and plants `P`. Place dividers between positions so that every section has exactly two seats
(plants can be anywhere). Count the ways, modulo 10⁹ + 7.

## Background

**The seats decide the sections.** Seats 1–2 form the first section, seats 3–4 the second, and so on. So the number of
seats must be even and not zero.

**Each divider has a free range.** Between seat 2 and seat 3, the divider can go into any of the gaps between them. If
seat 2 is at index `a` and seat 3 at index `b`, that is `b − a` choices. The choices for different dividers do not
affect each other, so multiply them.

## Approaches

### 1. Number the seats; each section holds seats 2i-1 and 2i; the divider between seat 2i and seat 2i+1 can go in any of the gaps between them, so multiply those gap sizes

**Complexity.** O(n).

<!-- code: multiply_gaps -->

## The general form

*Independent choices: count each choice, multiply.*

- 2147 Number of Ways to Divide a Long Corridor.
- 1573 Number of Ways to Split a String.

## Edge cases

- An odd number of seats, or none (0).

## Related problems

- 1573.
