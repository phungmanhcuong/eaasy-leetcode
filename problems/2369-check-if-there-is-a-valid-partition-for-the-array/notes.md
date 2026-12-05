## The task

Can the array be cut into consecutive pieces where each piece is two equal numbers, three equal numbers, or three numbers
going up by 1 (like 4, 5, 6)?

## Background

**DP over prefixes.** `ok[i]` says whether the first `i` numbers can be cut properly. The last piece has length 2 or 3,
so check those two options against `ok[i − 2]` and `ok[i − 3]`.

## Approaches

### 1. ok[i] = the first i numbers can be split into valid pieces; the last piece is two equal numbers, three equal numbers, or three numbers going up by 1

**Complexity.** O(n).

<!-- code: prefix_dp -->

## The general form

See [problem 91](../0091-decode-ways/README.md): cut a sequence into allowed pieces: DP over "the last piece".

- 2369 Check if There is a Valid Partition For The Array.
- 91 Decode Ways.

## Edge cases

- Exactly two equal numbers.

## Related problems

- 91.
