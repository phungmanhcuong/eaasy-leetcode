## The task

A chess knight stands on a phone keypad (digits 1-9 in a 3 × 3 block, 0 below the 8). Starting on any digit,
it makes `n − 1` knight moves, dialling the digit it stands on each time. Count the distinct numbers of
length `n`, modulo 10⁹ + 7.

## Background

**Counting walks of a fixed length in a graph.** Keys are nodes; knight moves are edges:

```text
0: 4 6     1: 6 8     2: 7 9     3: 4 8     4: 0 3 9
5: -       6: 0 1 7   7: 2 6     8: 1 3     9: 2 4
```

Let `ways[d]` be the number of dialled sequences of the current length ending on `d`. One more hop:

```text
next[to] = Σ ways[from]   over keys `from` with a move to `to`
```

Start with 1 for every key (length 1), apply `n − 1` times, sum. Each step is constant work (20 directed
moves): O(n) time, O(1) space.

**Key 5** has no moves: it contributes only the one-digit number "5".

**Shrinking the state by symmetry.** The keypad's symmetry makes keys equivalent: the four corners
(1, 3, 7, 9), the two sides (4, 6), the middles (2, 8) and zero behave identically within each class. Four
numbers suffice.

**For huge `n`: matrix power.** The step is linear: `ways' = M · ways` with the 10 × 10 adjacency matrix, so
`ways after n − 1 hops = M^(n−1) · 1`, computable in O(log n) matrix multiplications by repeated squaring. The
general method for "number of walks of length L" (and for linear recurrences such as 70, 509, 1220, 552).

## Approaches

### 1. DP over hops: the number of dialled numbers ending on each key, propagated along knight moves

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: dp_per_key -->

### 2. The same DP on four classes of equivalent keys (corners, sides, top-bottom middle, zero)

**Complexity.** O(n) time with a smaller constant.

**Choose it when** showing how symmetry reduces the state.

<!-- code: symmetry_classes -->

## The general form

*Count sequences of length n where each element restricts the next: DP over "last element", or a matrix
power.*

- 935 Knight Dialer (moves of a knight).
- 1220 Count Vowels Permutation (allowed successors of each vowel).
- 688 Knight Probability in Chessboard (probabilities instead of counts).
- 552 Student Attendance Record II, 790 Domino and Tromino Tiling.
- 70 Climbing Stairs, 509 Fibonacci Number (the smallest cases).

## Edge cases

- `n = 1` (10, including the 5).
- `n = 2` (20 = number of directed moves).
- Large `n` (the modulus).

## Related problems

- 1220 Count Vowels Permutation, 688 Knight Probability in Chessboard, 576 Out of Boundary Paths.
