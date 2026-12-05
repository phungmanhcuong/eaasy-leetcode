## The task

The *magical string* consists of the characters `1` and `2` and has this property: writing down the lengths of
its groups of equal characters reproduces the string itself.

```text
s      = 1 22 11 2 1 22 1 22 11 2 11 22 …
groups = 1 2  2  1 1 2  1 2  2  1 2  2  …        (the same sequence)
```

Return the number of `1`s among its first `n` characters.

## Background

**The string describes itself, so it can generate itself.** Its characters are, read in order, the **lengths of
its own groups**; and the groups alternate between `1`s and `2`s. That gives a construction with two positions:

- a **read** pointer: the next unread character tells how long the next group is;
- a **write** position at the end: append that many copies of the current digit, then switch the digit.

```text
start:  1 2 2            read at index 2 (value 2), next digit 1
append "11"  →  1 2 2 1 1          read → index 3 (value 1), next digit 2
append "2"   →  1 2 2 1 1 2        read → index 4 (value 1), next digit 1
append "1"   →  1 2 2 1 1 2 1      …
```

The read pointer always trails the write position (each read character produces at least one new character),
so the information needed is always available. The seed `1, 2, 2` is required because the first characters
describe themselves before the mechanism can start.

Generating `n` characters costs O(n); count the ones on the way.

**The pattern.** *A sequence defined by reading itself* (the Kolakoski sequence here; "look and say" in problem
38; the Golomb sequence) is built with a slow reader and a fast writer over the same array, a queue in
disguise: this is also how problem 264's pointers consume the ugly-number sequence that they are extending.

**Off-by-one care.** A group of two may run one character past `n`; either allocate a little extra and count
only positions below `n`, or generate freely and cut the result to `n` before counting.

## Approaches

### 1. Generate the string with a read pointer that says how long each group is

**Complexity.** O(n) time and space.

<!-- code: generate -->

## The general form

*Sequences generated from themselves with a read and a write position:*

- 481 Magical String (Kolakoski: run lengths).
- 38 Count and Say (each term is the run-length description of the previous one).
- 264 Ugly Number II, 313 Super Ugly Number (pointers into the sequence being built).
- 443 String Compression (run-length encoding in place).
- 779 K-th Symbol in Grammar (a self-similar sequence queried without building it).

## Edge cases

- n ≤ 3 (inside the seed).
- A group of two crossing position `n`.
- The largest n (10⁵ characters).

## Related problems

- 38 Count and Say, 443 String Compression, 264 Ugly Number II, 779 K-th Symbol in Grammar.
