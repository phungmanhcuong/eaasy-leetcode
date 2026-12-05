## The task

Give out all of `money` dollars to `children` children: each gets at least 1 dollar, and nobody gets exactly 4. Return the
most children who can get exactly 8 dollars, or −1 if the rules cannot be met.

## Background

**Start with 1 dollar each** (impossible if there is not enough money). Then give 7 more to as many children as possible:
they reach 8.

**Two bad endings to fix:**

- everyone already has 8 and money is left over: one child must take it, so one fewer has exactly 8;
- all but one child have 8 and the last would get exactly 4 (3 dollars left): move some money around, which costs one
  child their 8.

## Approaches

### 1. Give everyone 1 dollar first; then hand out 7 more to as many children as possible; fix the two bad endings: money left over with everyone at 8, or one child stuck at exactly 4

**Complexity.** O(1).

<!-- code: give_sevens -->

## The general form

*Greedy hand-outs with a few forbidden endings: do the greedy step, then patch the special cases.*

- 2591 Distribute Money to Maximum Children.
- 1103 Distribute Candies to People.

## Edge cases

- Not enough money for 1 each (−1).
- Exactly 4 left for the last child.

## Related problems

- 1103.
