## The task

In the **local name** of an e-mail address (the part before `@`), dots are ignored and everything from the
first `+` on is ignored. The domain name is taken literally. Count the distinct addresses that actually
receive mail.

## Background

**Canonical form + set.** Whenever several spellings denote the same object, map each spelling to one
**canonical representative** and count the distinct representatives:

```text
local, domain = split at '@'
local = (local up to the first '+') with the dots removed
key   = local + '@' + domain
```

**Rules apply to the local name only.** `a@lee.tcode.com` and `a@leetcode.com` are different; a `+` cannot
occur in the domain (given). Order of the two local rules: cut at `+` first, then drop dots (dots after the
`+` are discarded anyway).

**Cost.** Linear in the total length of the input.

**The same idea** with other canonical forms: sorted letters for anagrams (49), the difference pattern for
shifted strings (249), a normalised slope for lines (149), lower-cased / de-vowelled words (966), simplified
paths (71).

## Approaches

### 1. Normalise the local name (cut at '+', drop dots), keep the domain, collect in a set

**Complexity.** O(total length) time and space.

<!-- code: normalise_and_collect -->

## The general form

*Count or group objects up to an equivalence: canonical key + hash set / map.*

- 929 Unique Email Addresses.
- 49 Group Anagrams, 249 Group Shifted Strings.
- 966 Vowel Spellchecker (several keys of decreasing strictness).
- 804 Unique Morse Code Words, 893 Groups of Special-Equivalent Strings.
- 609 Find Duplicate File in System.

## Edge cases

- Dots in the domain (kept).
- Several `+` signs (cut at the first).
- Dots after the `+`.
- The same local name on different domains.

## Related problems

- 49 Group Anagrams, 804, 893, 966.
