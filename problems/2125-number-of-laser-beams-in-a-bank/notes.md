## The task

Each row of a bank has security devices (`1`). A laser beam joins two devices in different rows when every row between
them is empty. Count the beams.

## Background

**Empty rows do not matter.** Skip them. Then each device links to every device in the next non-empty row, so each pair
of neighbouring non-empty rows adds `count₁ · count₂` beams.

## Approaches

### 1. Count the devices in each row, skip empty rows, and add the product of each pair of consecutive non-empty rows

**Complexity.** O(m · n).

<!-- code: multiply_neighbours -->

## The general form

*Links only between neighbours: compress away the empty parts, then pair neighbours.*

- 2125 Number of Laser Beams in a Bank.
- 1189 Maximum Number of Balloons.

## Edge cases

- Only one non-empty row (0).

## Related problems

- 1189.
