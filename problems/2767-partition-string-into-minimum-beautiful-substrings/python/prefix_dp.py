class Solution:
    def minimumBeautifulSubstrings(self, s: str) -> int:
        powers = {bin(5 ** k)[2:] for k in range(8)}  # powers of 5 up to 15 bits, written in binary
        n = len(s)
        best = [0] + [inf] * n  # best[i]: fewest pieces for s[:i]
        for i in range(1, n + 1):
            for j in range(i):
                if s[j:i] in powers:
                    best[i] = min(best[i], best[j] + 1)  # last piece is s[j:i]
        return -1 if best[n] == inf else best[n]
