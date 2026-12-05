## The task

Each row has four numbers `a, b, c, m`. Return the rows where `((a^b mod 10)^c) mod m` equals `target`.

## Background

**Fast modular power.** The exponents go up to 1000, so do not compute `a^b` itself. Square-and-multiply, taking the remainder at
every step, keeps the numbers small.

## Approaches

### 1. For each row compute ((a^b mod 10)^c) mod m with fast modular power and keep the rows that give target

**Complexity.** O(n log(b + c)).

<!-- code: check_formula -->

## The general form

*Big powers modulo m: square-and-multiply with a remainder at every step.*

- 2961 Double Modular Exponentiation.
- 50 Pow(x, n).

## Edge cases

- `m = 1` (everything is 0).

## Related problems

- 50.
