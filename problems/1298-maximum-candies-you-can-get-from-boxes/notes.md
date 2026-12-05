## The task

Each box is open or locked and contains candies, keys to other boxes, and other boxes. You start with some
boxes. You can open a box if you have it **and** it is open or you have its key. Return the most candies you
can collect.

## Background

**A box needs two things: being in your hands and being unlockable.** These can arrive in either order:

- you get a box first and its key later, or
- you get the key first and the box later.

**BFS with a "ready" queue.** Keep three facts per box: do I hold it, can I open it, have I used it already.
A box goes into the queue the moment **both** conditions become true, whichever arrives second. When a box
is processed: take its candies, then

- for each key found: mark that box openable; if you already hold it, it is now ready;
- for each box found inside: mark it held; if it is openable, it is now ready.

Every box is opened at most once, so the work is linear in the input size.

**Why order does not matter.** Opening boxes only ever gives you more boxes and keys. Nothing is lost by
opening a box as soon as possible, so the final total is the same in any order.

**Related "unlock as you go" searches:** 841 (keys and rooms), 864 (keys in a grid), 1971.

## Approaches

### 1. BFS over boxes you hold: open a box when you hold it and it is open or you have its key; new keys can unlock boxes held earlier

**Complexity.** O(boxes + keys + contained boxes) time and space.

<!-- code: bfs_open_boxes -->

## The general form

*Collect resources that unlock more resources: a queue of items whose conditions are all met.*

- 1298 Maximum Candies You Can Get from Boxes.
- 841 Keys and Rooms.
- 864 Shortest Path to Get All Keys.

## Edge cases

- No starting boxes.
- A locked box whose key never appears.
- A key that arrives after its box.

## Related problems

- 841, 864.
