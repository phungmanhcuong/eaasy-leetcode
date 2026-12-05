## The task

Design a token system: each token lives for `timeToLive` time units after it is created or renewed. Renewing an
expired token does nothing. Count the tokens that are still alive at a given time. A token expiring at exactly
time `t` is already expired at `t`.

## Background

**Store each token's expiry time.** Generating or renewing sets it to `now + timeToLive` (renewing only if the
token is still alive). Counting checks which expiry times are after `now`.

**Faster counting:** keep the tokens in order of expiry and drop expired ones from the front. Not needed for
these limits.

## Approaches

### 1. Keep each token's expiry time in a map; renew only tokens still alive; count tokens whose expiry is after the current time

**Complexity.** O(1) for `generate` and `renew`, O(number of tokens) for counting.

<!-- code: expiry_map -->

## The general form

*Things that expire: store the expiry time, compare with "now".*

- 1797 Design Authentication Manager.
- 362 Design Hit Counter.

## Edge cases

- Expiring at exactly the current time (already expired).
- Renewing an expired token (nothing happens).

## Related problems

- 362.
