## The task

Design a URL shortener: `encode(longUrl)` returns a short URL, and `decode(shortUrl)` returns the original.
Any scheme is accepted as long as decoding an encoded URL gives the URL back.

## Background

**A short URL cannot contain the long one.** There are far more long URLs than short strings, so no
*computation* can turn every long URL into a 6-character string and back (that would be lossless compression of
arbitrary data). A shortener is therefore a **lookup table**: it issues a short key and **stores** the mapping.
The design questions are how keys are generated and what the table must guarantee.

**Scheme 1: a counter, written in base 62.** Number the URLs 0, 1, 2, … and encode the number with the 62
characters `0-9a-zA-Z` (problem 504's repeated division with a larger alphabet). Keys are as short as possible
(6 characters cover 62⁶ ≈ 5.7·10¹⁰ URLs) and never collide. Drawbacks: keys are **predictable** (anyone can
enumerate all stored URLs), and a single global counter is a bottleneck in a distributed system (solved in
practice by handing out ranges of ids to servers).

**Scheme 2: random keys.** Draw 6 random characters; if the key is taken, draw again. Unpredictable, no shared
counter; the price is a collision check against the table. With `k` keys in use the chance that a fresh draw
collides is `k / 62⁶`, negligible until the key space fills up.

**Scheme 3: hash the URL** (take some characters of a cryptographic hash). Deterministic, so the same URL gets
the same key without a second table; collisions between different URLs must still be detected and resolved
(for example by rehashing with a salt).

**Both directions.** `key → long URL` is needed for decoding. `long URL → key` is optional: with it, encoding
the same URL twice returns the same short URL (deduplication); without it, each call creates a new key.

The interview version of this problem is mostly a discussion of these trade-offs (key length, predictability,
collisions, deduplication, expiry, scaling); the code is a pair of hash maps.

## Approaches

### 1. Number the URLs with a counter and write the number in base 62

**Complexity.** O(1) per call (keys of at most 11 characters for a 64-bit counter).

**Choose it when** short keys and simplicity matter more than unpredictability.

<!-- code: counter_base62 -->

### 2. Draw a random 6-character key, retry on collision

**Complexity.** O(1) expected per call.

**Choose it when** keys must not be guessable.

<!-- code: random_key -->

## The general form

*Design problems that are a mapping plus an id scheme:*

- 535 Encode and Decode TinyURL.
- 271 Encode and Decode Strings (a reversible format: length prefixes; no table needed).
- 1500 Design a File Sharing System, 1797 Design Authentication Manager (issued ids with reuse or expiry).
- 146 LRU Cache, 460 LFU Cache (bounded tables with eviction).
- 504 Base 7, 168 Excel Sheet Column Title (the base conversion used for the keys).

## Edge cases

- The same long URL encoded twice (either the same key or two keys; both must decode correctly).
- A long URL that itself looks like a short URL.
- Very long URLs and special characters (they are stored, never parsed).
- A key collision in the random scheme.

## Related problems

- 271 Encode and Decode Strings, 297 Serialize and Deserialize Binary Tree, 504 Base 7, 146 LRU Cache.
