## The task

A gene is a string of 8 letters from `A, C, G, T`. One mutation changes one letter, and every intermediate gene
must be in a given **bank** of valid genes. Return the minimum number of mutations from `startGene` to
`endGene`, or −1.

## Background

Problem 127 (Word Ladder) with a four-letter alphabet. Genes are **nodes**, two genes that differ in exactly
one position are joined by an **edge**, and the question is the **shortest path** in this unweighted graph:
**breadth-first search**, which explores by increasing distance, so the first time the end gene is reached, the
distance is minimal.

**The graph is implicit.** Two ways to list a node's neighbours:

- **Generate:** change each of the 8 positions to each of the 3 other letters (24 candidates) and keep those
  found in the bank (a hash set). Cost per node: O(L · alphabet), independent of the bank's size.
- **Scan:** compare the node with every bank entry and keep those at Hamming distance 1. Cost per node:
  O(B · L).

Generation wins when the bank is large and the alphabet small; scanning wins when the bank is small and the
alphabet large. Here both are trivial (the bank has at most 10 genes); in Word Ladder (5000 words, 26 letters)
the choice matters.

**Visited marking.** Remove a gene from the "unused" set **when it is added to the queue**, not when it is
taken out, so that it cannot be queued twice from two parents.

**Details.** The start gene need not be in the bank; the end gene must be (otherwise −1 at once). Processing
the queue **level by level** gives the step count without storing a distance per node.

## Approaches

### 1. BFS: change one character to each other letter and keep the genes that are in the bank

**Complexity.** Each bank gene is expanded once into 24 candidates: O(B · L · 4) string operations.

**Choose it when** asked this question.

<!-- code: bfs_generate -->

### 2. BFS: scan the bank for genes that differ in one position

**Complexity.** O(B² · L).

**Choose it when** the bank is small; no candidate strings are built.

<!-- code: bfs_scan_bank -->

## The general form

*Shortest sequence of single-step changes between two states:* BFS on the implicit state graph.

- 433 Minimum Genetic Mutation, 127 Word Ladder (strings, one letter at a time).
- 752 Open the Lock (wheels, with forbidden states).
- 773 Sliding Puzzle, 1284 (board configurations).
- 126 Word Ladder II (all shortest paths: BFS layers + backtracking).
- Bidirectional BFS (search from both ends) when the branching factor is large.

## Edge cases

- The end gene is missing from the bank.
- An empty bank.
- The start gene appears in the bank.
- No chain of valid single mutations exists although the end gene is valid.

## Related problems

- 127 Word Ladder, 752 Open the Lock, 126 Word Ladder II, 1654.
