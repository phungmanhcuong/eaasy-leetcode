class Solution:
    def distinctSubseqII(self, s: str) -> int:
        mod = 1_000_000_007
        total = 1  # distinct subsequences of the prefix, including the empty one
        before = {}  # the value of `total` just before the previous occurrence of each letter
        for ch in s:
            # keep all old ones, append the letter to all of them; those created the same way last time repeat
            total, before[ch] = (2 * total - before.get(ch, 0)) % mod, total
        return (total - 1) % mod  # drop the empty subsequence
