class Solution:
    def minCut(self, s: str) -> int:
        n = len(s)
        # cuts[i]: fewest cuts for the first i characters; cuts[0] = -1 so that a whole-prefix palindrome costs 0
        cuts = list(range(-1, n))  # worst case: every character on its own
        for center in range(n):
            for lo, hi in ((center, center), (center, center + 1)):  # odd and even length
                while lo >= 0 and hi < n and s[lo] == s[hi]:
                    # s[lo..hi] is a palindrome: the prefix ending at hi is "prefix ending before lo" + this piece
                    if cuts[lo] + 1 < cuts[hi + 1]:
                        cuts[hi + 1] = cuts[lo] + 1
                    lo -= 1
                    hi += 1
        return cuts[n]
