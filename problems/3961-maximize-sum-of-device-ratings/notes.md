## The task

Each device holds `n` units; its rating is its smallest unit. A device may give one unit to another device, at most once. Return the largest possible
sum of ratings.

## Background

**Upper limits.**

- A device's rating can never beat its second-smallest unit: even after giving its smallest unit away, the second-smallest is still there.
- The overall smallest unit must end up in some device, and that device's rating is exactly that value.

So the total is at most (overall minimum) + (sum of second-smallests of all other devices). To make the subtracted device as cheap as possible, pick
the one with the smallest second-smallest.

**Reaching it.** Let that device be the *sink*. Every other device gives its smallest unit to the sink, so its rating rises to its second-smallest.
If the overall smallest unit started elsewhere, it moves to the sink this way too. The sink's rating is then the overall minimum.

**One unit per device.** Giving a unit away leaves the giver empty (rating 0), so nothing helps: the answer is the sum of all units.

## Approaches

### 1. A device can do no better than its second-smallest unit (by giving its smallest away), and whichever device ends up with the overall smallest unit is stuck at that value; so send every device's smallest unit to the device with the smallest second-smallest unit: total = overall minimum + sum of second-smallests - their minimum (with one unit per device, nothing helps)

**Complexity.** O(m · n).

<!-- code: sink_device -->

## The general form

*Prove an upper limit for each part, then build one plan that reaches all the limits at once.*

- 3961 Maximize Sum of Device Ratings.
- 1665 Minimum Initial Energy to Finish Tasks.

## Edge cases

- One unit per device (no moves help).
- One device (it cannot give to itself).

## Related problems

- 1029.
