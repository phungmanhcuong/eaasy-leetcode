## The task

A mouse and a cat move on a grid with walls and one piece of food. They take turns, the mouse first. On a turn,
a player may jump up to its jump length in one straight direction (not over walls), or stay put. The cat wins
if it lands on the mouse, reaches the food first, or if the game lasts very long. The mouse wins if it reaches
the food first. With perfect play, can the mouse win?

## Background

**A game position is: mouse cell, cat cell, whose turn.** With at most 64 cells, that is at most
64 · 64 · 2 = 8,192 positions.

**Solve it backwards from the endings.** Some positions are already decided (cat on mouse, cat on food, mouse
on food). Work backwards from them:

- if the player to move has **some** move into a position they win, they win here;
- if **every** move leads to a position they lose, they lose here. Count the moves that are still unknown;
  when the count reaches 0, the position is lost.

Positions that never get decided are ones where both players can keep the game going forever. The rule about
long games gives those to the cat.

**Why not just search forward with a turn limit?** It works, but needs a turn counter in the state, which makes
it much bigger and easy to get wrong. Working backwards handles endless play exactly.

**Related:** 913 (cat and mouse: the same backwards method on a graph).

## Approaches

### 1. List every position (mouse cell, cat cell, whose turn); mark the finished ones; work backwards: a position is a win for the player to move if one move reaches a win, and a loss once every move reaches a loss; anything left undecided goes on forever, which the cat wins

**Complexity.** O(cells² · (mouseJump + catJump)) time, O(cells²) space.

<!-- code: backwards_from_endings -->

## The general form

*Games that might never end: solve backwards from the finished positions; whatever stays undecided is a draw.*

- 1728 Cat and Mouse II.
- 913 Cat and Mouse.

## Edge cases

- The cat right next to the food.
- Walls that block jumps.
- The mouse reaching the food on its first move.

## Related problems

- 913.
