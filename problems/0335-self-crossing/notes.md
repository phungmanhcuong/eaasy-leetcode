## The task

Starting at the origin, you walk `distance[0]` north, `distance[1]` west, `distance[2]` south, `distance[3]`
east, and so on, turning left (counter-clockwise) after every move. Decide whether the path ever crosses or
touches itself.

## Background

**The brute force** stores all segments and tests every new one against all earlier ones: O(n²). The path's
rigid shape allows O(n) time with O(1) memory.

**Structure of the path.** Because every turn is a left turn, the path is a **spiral**. As long as it does not
cross, it is in one of two phases:

- **growing**: each move is longer than the move two steps earlier (`d[i] > d[i−2]`): the spiral winds outwards
  and can never hit itself;
- **shrinking**: once a move fails to be longer, the path is inside the last ring and must keep getting shorter
  to stay clear.

A crossing can therefore involve only **recent** segments. The new segment `i` is parallel to segments `i−2`
and `i−4` and adjacent to `i−1`; the candidates it can actually hit are the segments **3, 4 and 5 moves back**:

```text
case 1: hits segment i−3              case 2: meets segment i−4            case 3: hits segment i−5

      i−2                                   i−2                                  i−2
   ┌────────┐                            ┌────────┐                          ┌─────────┐
   │        │ i−3                    i−1 │        │ i−3                  i−1 │         │ i−3
   └────────┼──▶ …                       │        │                          │    i−5  │
      i−1   │ i                          ▼ i      ▲ i−4                      │   ┌─────┼───
                                         (same line, they touch)             └───┼──▶ i│  i−4
                                                                              i  (crosses i−5)
```

1. `d[i] ≥ d[i−2]` and `d[i−1] ≤ d[i−3]`: the path turned back and went at least as far as the opposite side.
2. `d[i−1] == d[i−3]` and `d[i] + d[i−4] ≥ d[i−2]`: segments `i` and `i−4` lie on the same line and meet.
3. `d[i−2] ≥ d[i−4]`, `d[i−1] ≤ d[i−3]`, `d[i] + d[i−4] ≥ d[i−2]` and `d[i−1] + d[i−5] ≥ d[i−3]`: after growing,
   the path turns inwards and reaches segment `i−5`.

Anything farther back is shielded by these: to reach an older segment the path would have to cross one of the
three first.

**Touching counts.** All comparisons include equality (`≥`, `≤`, `==`).

This is a problem where the algorithm is the case analysis; the transferable part is the argument that only a
**constant-size window of recent history** can matter, which turns an O(n²) geometric check into one pass.

## Approaches

### 1. A new segment can only cross the 3rd, 4th or 5th segment before it: check three patterns

**Complexity.** O(n) time, O(1) space.

<!-- code: three_cases -->

## The general form

*Self-intersection and path-shape questions on axis-aligned walks:*

- 335 Self Crossing (left turns only: constant window).
- 1496 Path Crossing (unit steps in any direction: a hash set of visited points).
- 874 Walking Robot Simulation, 1041 Robot Bounded In Circle (simulate; reason about the final direction).
- 54 / 59 Spiral Matrix (the outward spiral as shrinking boundaries).
- 391 Perfect Rectangle (many rectangles: corner counting and area).

## Edge cases

- Fewer than four moves (no crossing is possible).
- A closed square (the fourth move ends on the starting point: touching).
- A spiral that grows, then shrinks without touching.
- Case 2: the fifth move running into the first along the same line.

## Related problems

- 1496 Path Crossing, 54 Spiral Matrix, 1041 Robot Bounded In Circle, 391 Perfect Rectangle.
