## The task

Go through the devices in order. If a device's battery is above 0, test it, and lower the battery of every later device by 1 (not
below 0). Return how many devices get tested.

## Background

**No need to change the array.** After `t` tests, every later device has lost `t` percent. So a device is tested exactly when its
battery is still above the number of tests so far.

## Approaches

### 1. After t tests, every later battery has dropped by t; so device i is tested when its battery is still above t

**Complexity.** O(n).

<!-- code: count_tests -->

## The general form

*"Every action lowers all later items by 1": keep a counter instead of updating the array.*

- 2960 Count Tested Devices After Test Operations.
- 1529 Minimum Suffix Flips.

## Edge cases

- All batteries 0 (0).

## Related problems

- 1529.
