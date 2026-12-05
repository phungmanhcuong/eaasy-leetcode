class Solution:
    def longestPalindrome(self, s: str) -> str:
        # t = ^#a#b#a#$ : every palindrome of s becomes an odd palindrome of t; ^ and $ stop the expansion
        t = "^#" + "#".join(s) + "#$"
        n = len(t)
        radius = [0] * n  # radius[i] = length in s of the palindrome centred at t[i]
        center = right = 0  # the palindrome around `center` reaches t[right]
        for i in range(1, n - 1):
            if i < right:
                radius[i] = min(right - i, radius[2 * center - i])  # copy from the mirror position
            while t[i + radius[i] + 1] == t[i - radius[i] - 1]:
                radius[i] += 1
            if i + radius[i] > right:
                center, right = i, i + radius[i]
        best = max(range(n), key=lambda i: radius[i])
        start = (best - radius[best]) // 2
        return s[start:start + radius[best]]
