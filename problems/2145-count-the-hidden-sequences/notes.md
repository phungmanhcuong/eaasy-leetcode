## The task

The differences between neighbours of a hidden sequence are known. Every value must be between `lower` and `upper`.
How many hidden sequences are possible?

## Background

**Only the starting value is free.** The differences fix the shape. Start at 0 and track the highest and lowest values
reached: the shape spans `high − low`.

**Slide the shape into the allowed range.** It fits for `(upper − lower) − (high − low) + 1` starting values (or 0 if
negative). The running sum can pass 32 bits.

## Approaches

### 1. The differences fix the shape of the sequence; only its starting value is free; the shape spans (highest prefix - lowest prefix), so the start can take (upper - lower) - span + 1 values

**Complexity.** O(n).

<!-- code: prefix_range -->

## The general form

*Sequences known up to a shift: track the range of the prefix sums, then count the shifts that fit.*

- 2145 Count the Hidden Sequences.
- 1413 Minimum Value to Get Positive Step by Step Sum.

## Edge cases

- A shape wider than the allowed range (0).
- Running sums above 32 bits.

## Related problems

- 1413.
