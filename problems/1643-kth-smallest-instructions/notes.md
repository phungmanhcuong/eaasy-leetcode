## The task

To reach `(row, column)` from `(0, 0)` you move right (`H`) `column` times and down (`V`) `row` times. List
all such move strings in dictionary order (`H` comes before `V`) and return the `k`-th one.

## Background

**Count the strings in each block.** With `h` H's and `v` V's left, the strings that start with `H` are the
ways to arrange the remaining `h − 1` H's and `v` V's: `C(h − 1 + v, v)`. They all come before the strings
starting with `V`.

**So decide one letter at a time.** If `k` is within the `H` block, write `H`. Otherwise write `V` and subtract
the size of the `H` block from `k`. Repeat. This finds the answer without listing anything.

**Size.** At most 15 moves each way, so the counts stay below `C(30, 15)` ≈ 1.5 · 10⁸, which fits in an int.

See [problem 1415](../1415-the-k-th-lexicographical-string-of-all-happy-strings-of-length-n/README.md) and
60 for the same "skip whole blocks" idea.

## Approaches

### 1. At each step, the strings starting with H number C(h - 1 + v, v); if k fits in that block write H, otherwise skip the block and write V

**Complexity.** O((h + v)²) to build the binomials, O(h + v) to build the answer.

<!-- code: count_and_skip -->

## The general form

See [problem 1415](../1415-the-k-th-lexicographical-string-of-all-happy-strings-of-length-n/README.md): find
the k-th item by counting and skipping blocks.

- 1643 Kth Smallest Instructions.
- 60 Permutation Sequence.
- 1415 The k-th Lexicographical String of All Happy Strings of Length n.

## Edge cases

- Only one kind of move.
- `k` equal to the total count (the largest string).

## Related problems

- 60, 1415.
