## The task

Reverse an array of characters **in place**, with O(1) extra memory.

## Background

**Converging two pointers.** Reversal sends position `i` to position `n − 1 − i`. These positions pair up from
the outside in, so swap the two ends and move both pointers towards the middle until they meet. With an odd
length the middle element is its own partner and stays.

The loop condition `lo < hi` stops exactly at the middle: `n / 2` swaps.

**In place** means the input array itself must hold the result. In Python, `s = s[::-1]` only rebinds the local
name and leaves the caller's list unchanged; `s[:] = s[::-1]` or `s.reverse()` changes the list itself (the
slice version still builds a temporary copy).

**Reversal as a building block.** This three-line loop is used inside many other algorithms: rotating an array
by three reversals (189), reversing the words of a sentence (151, 186), the next permutation (31: reverse the
tail), palindrome checks (125: the same two pointers comparing instead of swapping), and reversing ranges of a
linked list (206, 92) where the same idea is expressed with pointers.

The recursive version shows the same pairing as a definition ("swap the ends, reverse the inside") and uses
O(n) stack: it does not meet the O(1) memory requirement and is here for comparison only.

## Approaches

### 1. Swap the two ends and move inwards

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: two_pointers -->

### 2. Recursion: swap the ends, then reverse the inside

**Complexity.** O(n) time, O(n) recursion stack.

**Choose it when** asked for a recursive formulation; state that it uses linear stack space.

<!-- code: recursion -->

## The general form

*Two pointers from both ends, meeting in the middle:*

| Problem | At each step |
|---|---|
| 344 Reverse String | swap |
| 345 Reverse Vowels of a String | skip non-vowels, then swap |
| 125 Valid Palindrome, 680 | compare |
| 167 Two Sum II, 11 Container With Most Water | move the pointer that cannot improve the result |
| 541 Reverse String II, 557 Reverse Words in a String III | the same reversal on sub-ranges |
| 189 Rotate Array | three reversals |

## Edge cases

- One character; an empty or two-character array.
- Odd and even lengths.

## Related problems

- 345 Reverse Vowels of a String, 541 Reverse String II, 151 Reverse Words in a String, 189 Rotate Array.
