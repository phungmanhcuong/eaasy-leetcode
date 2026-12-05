## The task

Plants stand at `x = 0, 1, …`; the river is at `x = −1`. Water them in order with a can of fixed size, starting full at
the river. You must refill (walking back to the river) when the can cannot fully water the next plant. Count the
steps.

## Background

**Simulate.** Moving from plant `i − 1` to plant `i` is one step. If the can is too empty for plant `i`, first walk
from plant `i − 1` back to the river (`i` steps) and come back (`i` steps).

## Approaches

### 1. Walk plant by plant; if the can holds too little for the next plant, walk back to the river (i steps) and return (i + 1 steps), then water it

**Complexity.** O(n).

<!-- code: walk_and_refill -->

## The general form

*Step-counting simulations: add the cost of each move as it happens.*

- 2079 Watering Plants.
- 2105 Watering Plants II.

## Edge cases

- A refill before every plant.

## Related problems

- 2105.
