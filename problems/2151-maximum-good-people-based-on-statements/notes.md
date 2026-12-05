## The task

There are `n ≤ 15` people. Each is good (always tells the truth) or bad (may say anything). `statements[i][j]` is
what person `i` says about person `j`: 1 = good, 0 = bad, 2 = no statement. Return the largest possible number of good
people.

## Background

**Guess, then check.** With at most 15 people there are only 2¹⁵ = 32,768 possible "who is good" guesses. A guess is
possible if every statement made by a person it calls good matches the guess. Bad people's statements do not matter.
Keep the biggest possible guess.

## Approaches

### 1. Guess which people are good (at most 2^15 guesses); a guess is consistent if every statement made by a good person matches the guess; keep the biggest consistent guess

**Complexity.** O(2ⁿ · n²).

<!-- code: try_every_good_set -->

## The general form

*Truth-teller puzzles with few people: try every assignment and check it.*

- 2151 Maximum Good People Based on Statements.
- 2044 Count Number of Maximum Bitwise-OR Subsets.

## Edge cases

- No statements at all (everyone can be good).

## Related problems

- 2044.
