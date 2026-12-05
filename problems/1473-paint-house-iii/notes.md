## The task

A street has `m` houses; some are already painted (colours 1…n), others (`0`) still need paint, with a known
cost for each colour. A *neighbourhood* is a block of neighbouring houses with the same colour. Paint the
unpainted houses so that there are exactly `target` neighbourhoods, as cheaply as possible. Return the cost,
or −1 if it cannot be done.

## Background

**What do we need to remember while going down the street?** Only two things: the colour of the last house,
and how many neighbourhoods we have made so far. So the DP state is (colour of the last house, groups so
far).

**Adding the next house in colour `c`:**

- if the house before also had colour `c`, it joins the same neighbourhood: groups stay the same;
- otherwise it starts a new neighbourhood: groups + 1.

A house that is already painted can only take its own colour, at cost 0.

**Size.** 100 houses × 20 colours × 100 groups × 20 previous colours = 4 million steps. (Keeping only the
two cheapest previous colours makes it 20 times faster, but is not needed here.)

**Related "paint house" DPs:** 256, 265 (paint house I and II), 1955.

## Approaches

### 1. cost[colour][groups] after each house; a house with the same colour as the previous keeps the group count, a different colour adds one

**Complexity.** O(m · n² · target) as written; O(m · n · target) with the "two cheapest" trick.

<!-- code: dp_house_colour_groups -->

## The general form

*DP along a row of items where the score depends on runs: remember the last item's choice and the number of
runs so far.*

- 1473 Paint House III.
- 256 Paint House.
- 265 Paint House II.

## Edge cases

- Houses already painted so that the count is wrong (−1).
- More neighbourhoods wanted than houses (−1).
- Nothing left to paint.

## Related problems

- 256, 265.
