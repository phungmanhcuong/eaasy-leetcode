class Solution:
    def longestPalindrome(self, s: str) -> str:
        def expand(lo: int, hi: int) -> Tuple[int, int]:
            """The longest palindrome s[lo:hi] (hi exclusive) grown from this centre."""
            while lo >= 0 and hi < len(s) and s[lo] == s[hi]:
                lo -= 1
                hi += 1
            return lo + 1, hi

        best = (0, 0)
        for i in range(len(s)):
            for lo, hi in (expand(i, i), expand(i, i + 1)):  # odd centre, even centre
                if hi - lo > best[1] - best[0]:
                    best = (lo, hi)
        return s[best[0]:best[1]]
