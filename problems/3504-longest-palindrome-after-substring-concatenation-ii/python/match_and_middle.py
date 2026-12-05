class Solution:
    def longestPalindrome(self, s: str, t: str) -> int:
        def longest_from_each_start(x: str) -> List[int]:
            """For each start index, the length of the longest palindrome starting there."""
            best = [0] * len(x)
            for center in range(2 * len(x) - 1):
                l, r = center // 2, center // 2 + center % 2
                while l >= 0 and r < len(x) and x[l] == x[r]:
                    best[l] = max(best[l], r - l + 1)
                    l, r = l - 1, r + 1
            return best

        n, m = len(s), len(t)
        start_s = longest_from_each_start(s) + [0]  # longest palindrome in s starting at i
        end_t = longest_from_each_start(t[::-1])  # end_t[m - 1 - j]: longest in t ending at j
        best = max(max(start_s), max(end_t))  # a palindrome from s alone or t alone
        match = [[0] * (m + 1) for _ in range(n + 1)]  # s going left from i matches t going right from j
        for i in range(n):
            for j in range(m - 1, -1, -1):
                if s[i] == t[j]:
                    match[i + 1][j] = (match[i][j + 1] if i > 0 and j + 1 < m else 0) + 1
                    middle = max(start_s[i + 1], end_t[m - j] if j > 0 else 0)  # from s after A, or t before B
                    best = max(best, 2 * match[i + 1][j] + middle)
        return best
