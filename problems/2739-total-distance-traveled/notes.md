## The task

A truck drives 10 km per litre. Each time 5 litres are used from the main tank, 1 litre moves over from the extra tank (if
it has any). Return the total distance.

## Background

**Simulate in steps of 5 litres**, moving a litre over when possible, then use whatever is left in the main tank.

## Approaches

### 1. Each time 5 litres are used from the main tank and the extra tank still has fuel, 1 litre moves over; simulate in steps of 5, then use what is left; the truck does 10 km per litre

**Complexity.** O(mainTank).

<!-- code: simulate_refills -->

## The general form

*"Every k used gives 1 back": simulate in chunks of k.*

- 2739 Total Distance Traveled.
- 1518 Water Bottles.

## Edge cases

- A refill that brings the tank back to 5 (another round).

## Related problems

- 1518.
