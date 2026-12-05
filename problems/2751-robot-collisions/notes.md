## The task

Robots on a line move left or right at the same speed. When two meet, the one with less health is removed and the other
loses 1 health; equal health removes both. Return the health of the survivors, in the input order.

## Background

**Like [asteroid collision](../0735-asteroid-collision/README.md).** Sort by position. Only a right-mover followed by a
left-mover can meet. Keep a stack of right-movers still alive. Each left-mover fights the top of the stack until it dies
or the stack is empty (then it escapes to the left).

## Approaches

### 1. Sort robots by position; keep a stack of robots moving right; a left-moving robot fights the stack top: the weaker one is removed and the stronger loses 1 health, equal ones both go; report survivors in input order

**Complexity.** O(n log n).

<!-- code: right_movers_stack -->

## The general form

See [problem 735](../0735-asteroid-collision/README.md): collisions between right- and left-movers: a stack of
right-movers.

- 2751 Robot Collisions.
- 735 Asteroid Collision.

## Edge cases

- Everyone moves the same way (no fights).
- Positions not sorted in the input.

## Related problems

- 735.
