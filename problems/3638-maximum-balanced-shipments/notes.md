## The task

Split parcels (in order) into shipments of consecutive parcels; parcels may be left out. A shipment is *balanced* if its last parcel is lighter
than its heaviest parcel. Return the most balanced shipments.

## Background

**Close each shipment as early as possible.** Scan from the left, keeping the heaviest parcel since the last shipment. The first parcel lighter
than that ends a balanced shipment right there. Ending early leaves the most parcels for later shipments.

## Approaches

### 1. Scan left to right keeping the largest weight since the last shipment; as soon as a weight is smaller than that, close a shipment here (ending early leaves the most room) and start over

**Complexity.** O(n).

<!-- code: close_at_first_drop -->

## The general form

*Most non-overlapping pieces with a rule: close each piece as soon as it is valid.*

- 3638 Maximum Balanced Shipments.
- 3557 Find Maximum Number of Non Intersecting Substrings.

## Edge cases

- Weights that never drop (0).

## Related problems

- 3557.
