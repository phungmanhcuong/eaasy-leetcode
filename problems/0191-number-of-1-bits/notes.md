## The task

Return the number of 1 bits in the binary representation of a positive integer (its *Hamming weight* or
*population count*). The follow-up: the function is called very often; how would you make it faster?

## Background

**The trick `n & (n − 1)`.** Subtracting 1 flips the lowest set bit to 0 and all lower bits (zeros) to 1; bits
above stay as they are. ANDing with the original therefore **clears exactly the lowest set bit**:

```text
n       = 1011 0100
n − 1   = 1011 0011
n&(n−1) = 1011 0000
```

Counting how many times this can be done before the number is zero counts the set bits, in as many steps as
there are ones (Kernighan's method). The same expression tests for a power of two (`n & (n − 1) == 0`, problem
231) and is the step of many bitmask loops (problem 37 used `mask &= mask − 1` to walk candidate digits). Its
companion `n & −n` isolates the lowest set bit.

**Counting in parallel.** The straightforward loop looks at 32 bits one by one. A divide-and-conquer on the word
does it in 5 steps: first every pair of neighbouring bits is replaced by their sum (a 2-bit number 0–2), then
neighbouring 2-bit fields are added into 4-bit fields, and so on. All fields are processed at once with masks:

```text
 1  0  1  1 | 0  1  0  0        bits
  01   10   |  01   00          counts per pair
    0011    |    0001           counts per nibble
        00000100                count for the byte = 4
```

The masks are those of problem 190 (`0x55…`, `0x33…`, `0x0f…`). Processors have this as a single instruction
(POPCNT); `Integer.bitCount` in Java and `int.bit_count()` in Python (3.10+) use it or this method.

**The follow-up.** A lookup table for bytes (256 entries, four lookups per call), the parallel method, or the
hardware instruction through the standard library.

## Approaches

### 1. Clear the lowest set bit until nothing is left

**Complexity.** One step per set bit: at most 32, often far fewer.

**Choose it when** asked this question; know why `n & (n − 1)` works.

<!-- code: clear_lowest_bit -->

### 2. Test each of the 32 bits

**Complexity.** Always 32 steps.

**Choose it when** the most direct version is wanted.

<!-- code: check_each_bit -->

### 3. Add neighbouring fields in parallel (5 steps)

**Complexity.** 5 steps, no loop, no branches.

**Choose it when** the follow-up is asked and no library call is allowed.

<!-- code: parallel_count -->

## The general form

*Count or enumerate set bits:*

- 191 Number of 1 Bits; 338 Counting Bits (`bits[i] = bits[i & (i − 1)] + 1`: the same trick as a DP).
- 461 Hamming Distance, 477 Total Hamming Distance: popcount of an XOR; or count per bit position.
- 231 Power of Two, 342 Power of Four, 326 Power of Three.
- 1356 Sort Integers by The Number of 1 Bits, 762 Prime Number of Set Bits.
- Iterating over the set bits or the sub-masks of a mask in bitmask DP (78, 698, 847).

## Edge cases

- A single set bit; all 31 low bits set.
- Bits far apart (the first approach takes two steps, not 31).

## Related problems

- 190 Reverse Bits, 338 Counting Bits, 231 Power of Two, 461 Hamming Distance.
