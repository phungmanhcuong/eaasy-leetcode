## The task

Design a sequence with `append(val)`, `addAll(inc)` (add to every number so far), `multAll(m)` (multiply every
number so far) and `getIndex(idx)` (the number at `idx` modulo 10⁹ + 7, or −1).

## Background

**Changing every number each time is too slow** (10⁵ calls on up to 10⁵ numbers).

**Keep one rule for everyone.** All changes so far add up to one rule of the form
`value = stored · mul + add`:

- `addAll(inc)`: `add += inc`.
- `multAll(m)`: `mul *= m` and `add *= m` (multiplying `stored · mul + add` by `m`).

**The problem: new numbers must not get the old changes.** When appending `val`, store the number that the
current rule turns into `val`:

```text
stored = (val − add) / mul
```

**Dividing modulo a prime.** Division becomes multiplication by the *modular inverse*: `mul^(p − 2) mod p`
(Fermat's little theorem). It always exists here because `mul` is a product of numbers from 1 to 100, never
a multiple of the prime 10⁹ + 7.

**Related "lazy" ideas:** 1381 (stack with increments), 1476.

## Approaches

### 1. Keep one global rule value = stored * mul + add; when appending, store the number with that rule undone (using a modular inverse), so later changes apply to everyone at once

**Complexity.** O(1) per call, O(log p) per `append` for the inverse.

<!-- code: global_mul_add -->

## The general form

*Apply the same change to everything: keep one combined change and store new items with it undone.*

- 1622 Fancy Sequence.
- 1381 Design a Stack With Increment Operation.

## Edge cases

- `getIndex` past the end (−1).
- Many multiplications (results wrap around the modulus).

## Related problems

- 1381.
