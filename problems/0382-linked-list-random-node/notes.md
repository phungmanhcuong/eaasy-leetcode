## The task

Given the head of a linked list, implement `getRandom()`: return the value of a node chosen **uniformly at
random**. The follow-up: the list is extremely long and its length is unknown; use no extra space.

## Background

**With random access it is trivial:** copy the values into an array and pick a random index. O(n) memory, O(1)
per call. The follow-up removes both the memory and the knowledge of the length.

**Reservoir sampling (size 1).** Walk the list once, keeping one candidate:

```text
for the i-th node (i = 1, 2, 3, …):   with probability 1/i, replace the candidate with this node
```

**Why every node ends up with probability 1/n.** Node `i` is the final answer if it is chosen at step `i` and
not replaced afterwards:

```text
P = (1/i) · (1 − 1/(i+1)) · (1 − 1/(i+2)) · … · (1 − 1/n)
  = (1/i) · (i/(i+1)) · ((i+1)/(i+2)) · … · ((n−1)/n)   =   1/n
```

The product telescopes. By induction: after `i` nodes, each of them is the candidate with probability `1/i`.

The algorithm never needs `n` in advance and uses O(1) memory: exactly what a **stream** requires (sampling a
line from a huge file, an event from a log). To sample `k` items, keep `k` candidates and let the i-th item
replace a random one of them with probability `k/i`.

**The trade-off.** Reservoir sampling walks the whole list on every call (O(n) per call, O(1) memory); the array
version pays O(n) memory once and answers in O(1). For a list that fits in memory and many calls, the array is
the practical choice; the reservoir is the answer to the follow-up.

**Random source.** `random.nextInt(i) == 0` (or `randrange(i) == 0`) is an event of probability exactly `1/i`.

## Approaches

### 1. Reservoir sampling: the i-th node replaces the choice with probability 1/i

**Complexity.** O(n) per call, O(1) extra space.

**Choose it when** the follow-up is asked (unknown length, no extra memory).

<!-- code: reservoir_sampling -->

### 2. Copy the values into an array once, then pick a random index

**Complexity.** O(n) time and space to build, O(1) per call.

**Choose it when** the list fits in memory and `getRandom` is called often.

<!-- code: array_copy -->

## The general form

*Choose uniformly among candidates that are seen one at a time:* reservoir sampling.

- 382 Linked List Random Node (all nodes are candidates).
- 398 Random Pick Index (the candidates are the positions that hold the target).
- 497 / 528 (weighted choice: prefix sums; or weighted reservoir sampling).
- 384 Shuffle an Array (a uniformly random *order*: Fisher-Yates, proved by the same telescoping product).
- 470 Implement Rand10() Using Rand7() (rejection sampling: another way to obtain exact uniformity).

## Edge cases

- A single node (always chosen).
- Equal values in different nodes (the probability is per node).

## Related problems

- 398 Random Pick Index, 384 Shuffle an Array, 528 Random Pick with Weight, 380.
