## The task

Return the smaller angle (in degrees) between the hour hand and the minute hand of a clock.

## Background

**Where each hand points (measured from 12 o'clock).**

- Minute hand: 360° in 60 minutes, so `6 × minutes`.
- Hour hand: 360° in 12 hours = 30° per hour, **plus** it keeps moving during the hour: 30° per 60 minutes
  = 0.5° per minute. So `30 × (hour mod 12) + 0.5 × minutes`.

**The angle between them** is the difference; the two hands make two angles that add to 360°, so take the
smaller one.

**Common mistake:** forgetting that the hour hand moves during the hour (at 3:30 it is halfway between 3 and
4).

## Approaches

### 1. Minute hand: 6 degrees per minute; hour hand: 30 degrees per hour plus 0.5 per minute; take the smaller of the two angles between them

**Complexity.** O(1).

<!-- code: hand_angles -->

## The general form

*Turn a story into formulas: angles, rates, positions.*

- 1344 Angle Between Hands of a Clock.
- 1185 Day of the Week.

## Edge cases

- 12 o'clock (hour 12 means 0°).
- Exactly opposite hands (180°).
- The angle that goes the other way round is smaller.

## Related problems

- 1185.
