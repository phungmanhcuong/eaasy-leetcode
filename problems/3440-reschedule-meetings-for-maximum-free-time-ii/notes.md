## The task

Same setup as [problem 3439](../3439-reschedule-meetings-for-maximum-free-time-i/README.md), but now you may move at most one meeting, and it may
go anywhere (also past other meetings). Return the longest free stretch.

## Background

**Try each meeting.** Take meeting `i` out. Its two neighbouring gaps join, plus its own time, as long as the meeting can go somewhere else:

- if some other gap (not touching meeting `i`) is at least as long as the meeting, put it there: free time = left gap + meeting + right gap;
- otherwise it can only slide to one side: free time = left gap + right gap.

**Fast check.** The largest gap not touching meeting `i` is the larger of a prefix maximum and a suffix maximum of the gaps.

## Approaches

### 1. Try moving each meeting: its two neighbouring gaps always join; if some other gap is long enough to hold the meeting, its own time is freed too; prefix and suffix maximums of the gaps answer that check in O(1)

**Complexity.** O(n).

<!-- code: move_one_meeting -->

## The general form

*"Best item to remove or move": prefix and suffix maximums give the best of everything else in O(1).*

- 3440 Reschedule Meetings for Maximum Free Time II.
- 3439 Reschedule Meetings for Maximum Free Time I.

## Edge cases

- No other gap is big enough.

## Related problems

- 3439.
