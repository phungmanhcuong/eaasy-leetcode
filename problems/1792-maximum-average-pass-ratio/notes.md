## The task

Each class has `pass` students out of `total` who will pass. You can add `extraStudents` brilliant students, each
to any class, and each will pass. Maximise the average pass ratio over all classes.

## Background

**Add students one at a time, each where it helps most.** Adding one passing student to a class raises its ratio
by `(p + 1)/(t + 1) − p/t`. This gain gets smaller each time you add to the same class, so greedily giving each
student to the class with the biggest current gain is optimal.

**A max-heap** keeps the class with the biggest gain on top. Take it, add the student, put it back with its new
gain.

**Related "diminishing returns" greedies:** 1648, 2233, 871.

## Approaches

### 1. Each extra student goes to the class whose pass ratio would rise the most, (p + 1) / (t + 1) - p / t; a max-heap keeps that class on top

**Complexity.** O((n + extraStudents) log n) time, O(n) space.

<!-- code: heap_by_gain -->

## The general form

*Hand out units one by one when each extra unit helps less: always give it where it helps most (a heap).*

- 1792 Maximum Average Pass Ratio.
- 1648 Sell Diminishing-Valued Colored Balls.
- 2233 Maximum Product After K Increments.

## Edge cases

- A class where everyone already passes (adding helps nothing).

## Related problems

- 1648, 2233.
