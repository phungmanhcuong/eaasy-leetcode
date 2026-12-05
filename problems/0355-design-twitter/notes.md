## The task

Design a small Twitter: `postTweet(user, tweetId)`, `follow(a, b)`, `unfollow(a, b)`, and `getNewsFeed(user)`,
which returns the ids of the **10 most recent** tweets posted by the user or by anyone the user follows, newest
first.

## Background

A data-modelling exercise followed by a known algorithm.

**The data.**

- `tweets`: user → list of that user's tweets in posting order;
- `following`: user → **set** of followees (a set makes follow/unfollow idempotent and O(1));
- a **global clock**: tweet ids say nothing about time, so each tweet is stamped with a counter that increases
  with every post. Without it, tweets of different users cannot be ordered.

Maps with default values handle users that have never been seen (no "create user" operation exists).

**The feed is a merge of sorted lists.** Each author's tweets are already sorted by time. The 10 most recent
overall are the first 10 elements of the **k-way merge** of those lists, read from their newest ends:
problem 23. Put each author's newest tweet in a max-heap by time; pop the newest, and push the same author's
next older tweet. Stop after 10 pops. The work is O(f) to set up for `f` followees plus 10 heap operations,
independent of how many tweets exist.

**The simple version.** Only the 10 newest tweets of each author can possibly appear, so collecting those
(10·f items) and sorting is also correct, and for small `f` just as good. Stating this bound, then improving it
with the heap, is a good way to present the solution.

**Design questions worth raising.** This is the *pull* model (compute the feed when it is read). Real systems
often *push* (fan-out on write: append each new tweet to every follower's precomputed feed), trading write cost
and storage for fast reads; users with millions of followers are handled by a hybrid. Also: a user implicitly
"follows" themselves for the feed, and unfollowing must not remove the user's own tweets.

## Approaches

### 1. Per-user tweet lists with timestamps; the feed is a k-way merge with a max-heap

**Complexity.** `postTweet`, `follow`, `unfollow` O(1); `getNewsFeed` O(f + 10 log f).

**Choose it when** asked this question.

<!-- code: merge_with_heap -->

### 2. The feed collects the last 10 tweets of every followee and sorts them

**Complexity.** `getNewsFeed` O(f log f) with at most 10 tweets per source.

**Choose it when** a short, clearly correct version is wanted first.

<!-- code: collect_and_sort -->

## The general form

See the k-way merge table in [problem 23](../0023-merge-k-sorted-lists/README.md). Design problems built from
hash maps plus one ordered structure:

- 355 Design Twitter (maps + heap merge).
- 146 LRU Cache, 460 LFU Cache (map + linked list).
- 1396 Design Underground System, 2353 Design a Food Rating System (maps + sorted sets).
- 362 Design Hit Counter, 933 Number of Recent Calls (timestamps in a queue).

## Edge cases

- A feed for a user who has not posted and follows nobody.
- More than 10 candidate tweets.
- Following twice, unfollowing someone not followed.
- Tweet ids that are not in posting order.

## Related problems

- 23 Merge k Sorted Lists, 146 LRU Cache, 373 Find K Pairs with Smallest Sums, 1396.
