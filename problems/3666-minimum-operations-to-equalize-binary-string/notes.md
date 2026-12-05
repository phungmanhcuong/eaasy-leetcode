## The task

One operation flips exactly `k` different positions of a binary string. Return the fewest operations to make every character `1`, or −1.

## Background

**Count flips per position.** After `t` operations there were `t · k` flips in total. Each `0` must be flipped an odd number of times and each `1` an
even number of times, and no position more than `t` times (once per operation).

**When does `t` work?**

- `t · k ≥ zeros` (each `0` needs at least one flip);
- `t · k − zeros` is even (the extra flips come in pairs on the same positions);
- the flips fit: a `0` can take at most the largest odd number `≤ t`, a `1` the largest even number `≤ t`.

These conditions are enough to arrange the flips into operations of exactly `k` different positions. Try `t = 1, 2, …`; beyond about `2n` nothing
new becomes possible, so stop there with −1.

## Approaches

### 1. With t operations there are t * k flips in total; each 0 needs an odd number of flips and each 1 an even number, all at most t; that works when t * k >= zeros, t * k - zeros is even, and the flips fit within those limits; try t = 0, 1, 2, ... up to a safe bound

**Complexity.** O(n).

<!-- code: check_each_count -->

## The general form

*"Fewest rounds of exactly k flips": count flips per position, and check parity and capacity for each round count.*

- 3666 Minimum Operations to Equalize Binary String.
- 2380 Time Needed to Rearrange a Binary String.

## Edge cases

- Already all `1` (0).
- `k = n` (every operation flips everything).

## Related problems

- 995.
