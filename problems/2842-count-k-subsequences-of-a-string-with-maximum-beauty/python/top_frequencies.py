class Solution:
    def countKSubsequencesWithMaxBeauty(self, s: str, k: int) -> int:
        mod = 1_000_000_007
        counts = sorted(Counter(s).values(), reverse=True)
        if k > len(counts):
            return 0  # not enough different letters
        cut = counts[k - 1]  # the smallest count we must use
        ways = 1
        forced = 0
        for f in counts:
            if f > cut:
                ways = ways * f % mod  # always chosen; any copy of it
                forced += 1
        tied = counts.count(cut)
        need = k - forced  # how many tied letters we still choose
        return ways * comb(tied, need) * pow(cut, need, mod) % mod
