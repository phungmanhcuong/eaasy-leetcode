## The task

Put `n` numbers into slots numbered 1 to `numSlots` (at most 9), with at most two numbers per slot. Each number earns
`number AND slot`. Maximise the total.

## Background

**Turn each slot into two places.** Then every place holds at most one number, and there are at most 18 places. A mask
of which places are used describes everything that matters.

**DP over masks.** The number of used places tells which number comes next. Try putting it into each free place and
take the best total. That is at most 2¹⁸ · 18 ≈ 4.7 million steps.

## Approaches

### 1. Treat each slot as two places (2 * numSlots places, at most 18); dp over the mask of used places: the next number goes into any free place, earning number AND slot

**Complexity.** O(2^(2s) · 2s) for `s` slots.

<!-- code: slot_mask_dp -->

## The general form

See [problem 1879](../1879-minimum-xor-sum-of-two-arrays/README.md): assignment with few targets: a bitmask of used
targets, and the count of set bits tells which item is next. Slots with capacity 2 become two targets each.

- 2172 Maximum AND Sum of Array.
- 1879 Minimum XOR Sum of Two Arrays.

## Edge cases

- Fewer numbers than places.

## Related problems

- 1879.
