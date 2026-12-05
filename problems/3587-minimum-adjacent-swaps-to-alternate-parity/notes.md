## The task

Swap neighbouring numbers so that no two neighbours have the same parity (odd next to even all the way). Return the fewest swaps, or −1.

## Background

**Counts decide the pattern.** The numbers of evens and odds can differ by at most 1, or it is impossible. With equal counts, the even numbers may
start on spot 0 or spot 1; otherwise the larger group starts.

**Cost of one pattern.** Only the even numbers need to be placed (the odd ones fill the rest). The `k`-th even number goes to the `k`-th even slot,
since crossing two evens never helps. Each neighbour swap moves one even number one spot, so the fewest swaps is the total distance.

## Approaches

### 1. The parities must alternate, so the even numbers must sit on every other spot; try starting with even and starting with odd (if the counts allow); moving the k-th even number to the k-th even slot costs their distance, and the fewest swaps is the total distance

**Complexity.** O(n).

<!-- code: evens_to_slots -->

## The general form

*Fewest neighbour swaps to put one kind of item on given spots: match them in order and add the distances.*

- 3587 Minimum Adjacent Swaps to Alternate Parity.
- 1536 Minimum Swaps to Arrange a Binary Grid.

## Edge cases

- Counts too far apart (−1).
- Already alternating (0).

## Related problems

- 1703.
