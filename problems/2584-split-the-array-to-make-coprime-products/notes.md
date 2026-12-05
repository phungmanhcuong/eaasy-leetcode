## The task

A split after index `i` is *valid* if the product of the left part and the product of the right part share no factor
(gcd 1). Return the smallest valid `i`, or −1.

## Background

**Coprime means no prime on both sides.** So a prime that appears at some index must have all its appearances on one side.

**Track how far the left part must reach.** Record the last index of every prime. Walking left to right, every prime met so
far forces the left part to extend to that prime's last index. The first `i` where this required reach is `i` itself is a
valid cut. This is the same idea as [problem 763](../0763-partition-labels/README.md).

The products are never computed; they would be huge.

## Approaches

### 1. A split after index i works when no prime appears on both sides; record each prime's last index, then walk left to right tracking how far the primes seen so far reach; the first i where that reach is i itself is the answer

**Complexity.** O(n · √max).

<!-- code: prime_reach -->

## The general form

See [problem 763](../0763-partition-labels/README.md): cut where nothing seen so far appears later: track the farthest
last occurrence.

- 2584 Split the Array to Make Coprime Products.
- 763 Partition Labels.

## Edge cases

- Ones (no primes at all).
- No valid cut (−1).

## Related problems

- 763.
