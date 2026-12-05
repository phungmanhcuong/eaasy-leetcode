## The task

Remove as few numbers as possible so the XOR of the rest equals `target` (an empty array has XOR 0). Return that count, or −1.

## Background

**Maximise what you keep.** Values are below 2¹⁴, so every XOR of kept numbers is below 2¹⁴. For each possible XOR, track the most numbers that can be
kept to reach it. Each new number is either removed (no change) or kept (XOR changes, count +1).

## Approaches

### 1. Values are below 2^14, so track, for every possible XOR, the most numbers that can be kept to reach it; each number is kept or removed; the answer is n minus the most kept for target

**Complexity.** O(n · 2¹⁴).

<!-- code: keep_most -->

## The general form

*Subset with a target XOR and a best count: DP over the XOR value.*

- 3877 Minimum Removals to Achieve Target XOR.
- 1879 Minimum XOR Sum of Two Arrays.

## Edge cases

- Target 0 (removing everything always works).
- Target out of reach (−1).

## Related problems

- 1879.
