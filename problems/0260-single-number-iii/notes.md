## The task

In an array every value appears exactly twice, except **two** values that appear once. Return those two, in any
order, in linear time and constant extra memory.

## Background

**XOR of everything is no longer the answer.** In problem 136 (one single value) the pairs cancelled and the
single remained. With two singles `a` and `b`, the XOR of all numbers is `a ^ b`: both are mixed into one value
and cannot be read off directly.

**Reduce to two instances of problem 136.** `a ≠ b`, so `a ^ b ≠ 0`: it has at least one bit set, and a set bit
in `a ^ b` is a position where **`a` and `b` differ**. Pick one such bit and split *all* numbers into two groups
by that bit:

```text
group 0: numbers with the bit clear          group 1: numbers with the bit set
```

- `a` and `b` land in **different** groups (they differ at that bit);
- the two copies of any other value land in the **same** group (they are equal).

So each group is "every value twice, except one": XOR each group separately and the two singles appear.

**Picking a bit: `x & −x`** isolates the lowest set bit (the companion of `x & (x − 1)` from problem 191). In
two's complement it also works when the only differing bit is the sign bit (`−2³¹ & 2³¹ … = −2³¹`, a single
bit), so the extreme values need no special care in Java; in Python negative numbers behave as if they had
infinitely many leading ones, and `x & bit` still tests the right position.

The technique, **use one distinguishing property to partition a mixed problem into two clean ones**, is the
reusable idea. It is the same move as partitioning around a pivot in quickselect.

## Approaches

### 1. XOR of all, then split the numbers by one differing bit

**Complexity.** Two passes: O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: xor_split -->

### 2. Hash set: add on first sight, remove on second

**Complexity.** O(n) time, O(n) space: the reference version.

<!-- code: hash_set -->

## The general form

See the table in [problem 136](../0136-single-number/README.md): *find what is unpaired with an operation in
which pairs cancel.* Related splitting arguments:

- 260 Single Number III: split by a differing bit.
- 645 Set Mismatch, "one missing and one duplicated number": XOR of the values and the indices gives
  `missing ^ duplicate`; split by a bit in the same way.
- 137 Single Number II: counting bits modulo 3 instead.
- 421 Maximum XOR of Two Numbers: choosing bits greedily with a trie.

## Edge cases

- The two singles differ only in the sign bit.
- One single is 0.
- Negative numbers; the extreme 32-bit values.
- An array of just the two singles.

## Related problems

- 136 Single Number, 137 Single Number II, 645 Set Mismatch, 268 Missing Number.
