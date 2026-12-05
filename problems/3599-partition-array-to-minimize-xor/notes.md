## The task

Cut the array into exactly `k` non-empty consecutive pieces. Each piece has a value: the XOR of its numbers. Make the largest piece value as small as
possible and return it.

## Background

**Split DP.** `best[j][i]` is the best result for the first `i` numbers cut into `j` pieces. The last piece runs from some `t` to `i − 1`; its XOR is
`prefixXor[i] ^ prefixXor[t]`. Take the larger of that and `best[j − 1][t]`, and the smallest over all `t`.

## Approaches

### 1. best[j][i] = smallest possible largest-piece XOR when the first i numbers are cut into j pieces; the last piece's XOR comes from prefix XORs, so try every start for it

**Complexity.** O(k · n²).

<!-- code: split_xor_dp -->

## The general form

*"Cut into k pieces, minimise the worst piece": DP over (pieces, prefix), with prefix values giving each piece's score.*

- 3599 Partition Array to Minimize XOR.
- 410 Split Array Largest Sum.

## Edge cases

- `k = n` (each number alone).

## Related problems

- 410.
