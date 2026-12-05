## The task

Repeatedly remove two equal numbers. Return `[pairs removed, numbers left]`.

## Background

**Each value on its own.** A value with count `c` gives `c / 2` pairs and leaves `c % 2` behind.

## Approaches

### 1. Count each number; every count c gives c / 2 pairs and c % 2 leftovers

**Complexity.** O(n).

<!-- code: pairs_and_leftovers -->

## The general form

*Pairing equal items: count, then divide by 2.*

- 2341 Maximum Number of Pairs in Array.
- 2206 Divide Array Into Equal Pairs.

## Edge cases

- One number.

## Related problems

- 2206.
