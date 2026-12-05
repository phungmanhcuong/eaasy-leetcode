## The task

Seats are `A`–`D` in each row; `A` and `D` are windows next to middles `B` and `C`. Booking costs 1 second, except a window seat costs 3 if its middle
neighbour is already booked. `toggle` books or frees a seat. Report the total cost of the booked seats (in the order they were booked), and the smallest
possible total over any booking order.

## Background

**Costs are fixed when booked.** Store each booked seat's cost at the moment it was booked, and keep a running total. Freeing a seat subtracts its cost.

**The best order.** Book every window seat before its middle neighbour; then every seat costs 1. So the minimum is just the number of booked seats.

## Approaches

### 1. Remember the cost each booked seat paid when it was booked (1, or 3 for a window seat whose middle neighbour was already booked) and keep their sum; the best order books windows before middles, so the minimum is just the number of booked seats

**Complexity.** O(1) per call (on average, with a hash map).

<!-- code: costs_per_seat -->

## The general form

*Totals that change with add/remove events: store each item's contribution when it is added.*

- 4080 Design Bus Seat Booking System.
- 855 Exam Room.

## Edge cases

- Freeing a seat and booking it again (the new cost depends on its neighbour at that time).

## Related problems

- 3815.
