## The task

A deck is processed repeatedly: **reveal** the top card (remove it), then move the next top card to the
**bottom**; until no cards remain. Order the given cards so that they are revealed in increasing order.
Return the deck from top to bottom.

## Background

**The process does not depend on the card values.** It defines a fixed order in which the **positions**
`0 … n − 1` are revealed. So:

1. simulate the process on a queue of position indices to learn that order;
2. give the smallest card to the position revealed first, the next smallest to the second, and so on.

```text
queue = [0, 1, …, n−1]
for card in sorted(deck):
    res[queue.pop_front()] = card
    if queue: queue.push_back(queue.pop_front())
```

**Decoupling structure from values** ("simulate on indices, then fill in") is the reusable idea: whenever a
procedure permutes items independently of their content, run it once on labels.

**Alternative: run the film backwards.** Start from the end state (empty) and undo the steps from the last
revealed card (the largest) to the first:

```text
forward step:   reveal top;  move new top to bottom
inverse step:   move bottom to top;  put the card on top
```

**Both are O(n log n)** because of the sort; the simulation itself is linear.

**Relatives.** Queue-rotation simulations: 1823 / Josephus (find the winner of the circular game), 2073
(time needed to buy tickets), 649 (Dota2 senate), 1700.

## Approaches

### 1. Run the reveal process on a queue of positions and hand out the sorted cards in the order the positions are revealed

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: simulate_positions -->

### 2. Undo the process from the largest card: rotate the bottom card to the top, then put the next card on top

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** the inverse-process argument is preferred.

<!-- code: build_backwards -->

## The general form

*A value-independent shuffling procedure: simulate it on indices, or invert it.*

- 950 Reveal Cards In Increasing Order.
- 1823 Find the Winner of the Circular Game (Josephus).
- 649 Dota2 Senate, 2073 Time Needed to Buy Tickets.
- 1470 Shuffle the Array, 384 Shuffle an Array.
- 936 Stamping The Sequence (inverting a process).

## Edge cases

- One or two cards.
- Odd and even deck sizes (the rotation pattern differs).
- The input order is irrelevant (it is sorted first).

## Related problems

- 1823, 649 Dota2 Senate, 622 Design Circular Queue.
