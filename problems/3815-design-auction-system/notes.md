## The task

Build an auction system: add a bid (replacing the user's old bid on that item), update a bid, remove a bid, and find the highest bidder of an item
(on equal amounts, the higher user id), or −1 if the item has no bids.

## Background

**A heap per item, with lazy removal.** A map holds each user's current bid on each item. Every add or update pushes `(amount, user)` into the item's
max-heap. Changed or removed bids leave old entries behind; a query pops entries from the top until one matches the map.

## Approaches

### 1. Keep the current bids in a map from (user, item) to amount, and one max-heap per item ordered by (amount, user); every add or update pushes a new entry, and a query drops heap entries that no longer match the map

**Complexity.** O(log n) per call, amortised.

<!-- code: lazy_heaps -->

## The general form

*"Current best" with changes and removals: heaps with lazy deletion, checked against a map of the true values.*

- 3815 Design Auction System.
- 3408 Design Task Manager.

## Edge cases

- An item with no bids left (−1).
- Equal amounts (the higher user id wins).

## Related problems

- 3408.
