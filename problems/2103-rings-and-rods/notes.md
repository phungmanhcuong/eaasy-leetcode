## The task

Rings of colors R, G and B are placed on rods 0–9, described as color–rod pairs. Count the rods that have all three
colors.

## Background

**Remember which colors each rod has** (a set, or a 3-bit mask), then count the rods with all three.

## Approaches

### 1. Give each rod a 3-bit mask of the colors on it; count rods whose mask has all three bits

**Complexity.** O(n).

<!-- code: color_masks -->

## The general form

*"Has all kinds": one bit per kind, check for the full mask.*

- 2103 Rings and Rods.
- 1832 Check if the Sentence Is Pangram.

## Edge cases

- One ring.

## Related problems

- 1832.
