class Solution:
    def distinctSubseqII(self, s: str) -> int:
        mod = 1_000_000_007
        ends = [0] * 26  # ends[c]: distinct non-empty subsequences seen so far that end with letter c
        for ch in s:
            # the one-letter subsequence plus every earlier subsequence extended by this letter;
            # this replaces the old count, because all the old ones are produced again
            ends[ord(ch) - 97] = (sum(ends) + 1) % mod
        return sum(ends) % mod
