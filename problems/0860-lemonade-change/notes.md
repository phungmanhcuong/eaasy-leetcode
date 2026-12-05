## The task

Lemonade costs 5. Customers pay in order with a 5, 10 or 20 bill, and you start with no money. Decide whether
every customer can be given correct change.

## Background

**Simulate with two counters.** Only 5s and 10s are ever given as change (a 20 is never useful), so the state
is the number of each.

| Bill | Change due | How |
|---|---|---|
| 5 | 0 | keep it |
| 10 | 5 | one 5 |
| 20 | 15 | **10 + 5** if possible, otherwise 5 + 5 + 5 |

**The greedy choice: spend the 10 first.** For a 20 there are two ways to give 15. A 5 can do everything a 10
can do and more: 5s are needed as change for 10s **and** for 20s, whereas a 10 is useful only for 20s. So
giving `10 + 5` keeps the more flexible bills. Formally (exchange argument): compare the two tills after the customer. Giving `10 + 5` leaves two more 5s and
one 10 fewer than giving `5 + 5 + 5`. Whatever the other till does later can be imitated: where it hands out its
extra 10 (only ever as part of the change for a 20), hand out two 5s instead. So `10 + 5` is never worse.

**Why greedy change-making works here.** The denominations 5, 10, 20 each divide the next (a *canonical* coin
system), where taking the largest usable denomination is optimal. For arbitrary denominations it is not (322
Coin Change needs DP).

**Do not track the 20s**: they never leave the till.

## Approaches

### 1. Count the 5 and 10 bills; for a 20 give 10 + 5 when possible, otherwise three 5s

**Complexity.** O(n) time, O(1) space.

<!-- code: greedy_counters -->

## The general form

*Greedy with a small inventory: keep the most flexible resource for later.*

- 860 Lemonade Change.
- 322 Coin Change (general denominations: DP), 518 Coin Change II.
- 134 Gas Station, 1217 Minimum Cost to Move Chips.
- 2591 Distribute Money to Maximum Children.
- 1518 Water Bottles (exchange simulation).

## Edge cases

- The first customer pays with a 10 or a 20.
- A 20 when only 5s are available (three are needed).
- A 20 with one 10 and one 5 (possible), with a 10 but no 5 (impossible).

## Related problems

- 322 Coin Change, 134 Gas Station, 1518 Water Bottles.
