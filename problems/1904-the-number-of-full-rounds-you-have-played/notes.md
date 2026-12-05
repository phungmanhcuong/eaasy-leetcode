## The task

Game rounds start every 15 minutes (`00:00`, `00:15`, …). Given a login and a logout time (logout may be the next
day), how many **full** rounds did you play?

## Background

**Round to the 15-minute grid.** The first full round starts at the login time rounded **up** to a multiple of 15;
the last full round ends at the logout time rounded **down**. The number of rounds between them is the difference
divided by 15 (or 0 if negative).

If logout is earlier than login, the session went past midnight: add 24 hours to the logout.

## Approaches

### 1. Turn times into minutes (add a day if logout is earlier); round login up and logout down to multiples of 15; the full rounds are the difference / 15

**Complexity.** O(1).

<!-- code: round_times -->

## The general form

*Count whole blocks inside a time span: round the start up and the end down.*

- 1904 The Number of Full Rounds You Have Played.
- 1736 Latest Time by Replacing Hidden Digits.

## Edge cases

- A session shorter than a round (0).
- Past midnight.

## Related problems

- 1736.
