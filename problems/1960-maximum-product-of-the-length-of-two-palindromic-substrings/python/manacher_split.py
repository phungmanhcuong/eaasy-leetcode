class Solution:
    def maxProduct(self, s: str) -> int:
        n = len(s)
        rad = [0] * n  # the odd palindrome around c has length 2 * rad[c] - 1
        l, r = 0, -1
        for i in range(n):  # Manacher's algorithm (odd lengths)
            k = 1 if i > r else min(rad[l + r - i], r - i + 1)
            while i - k >= 0 and i + k < n and s[i - k] == s[i + k]:
                k += 1
            rad[i] = k
            if i + k - 1 > r:
                l, r = i - k + 1, i + k - 1
        end_best = [0] * n  # longest odd palindrome ending exactly at i (then at or before i)
        start_best = [0] * n  # longest odd palindrome starting exactly at i (then at or after i)
        for c, k in enumerate(rad):
            end_best[c + k - 1] = max(end_best[c + k - 1], 2 * k - 1)
            start_best[c - k + 1] = max(start_best[c - k + 1], 2 * k - 1)
        for i in range(n - 2, -1, -1):
            end_best[i] = max(end_best[i], end_best[i + 1] - 2)  # trim one letter from each end
        for i in range(1, n):
            start_best[i] = max(start_best[i], start_best[i - 1] - 2)
        for i in range(1, n):
            end_best[i] = max(end_best[i], end_best[i - 1])  # ending at or before i
        for i in range(n - 2, -1, -1):
            start_best[i] = max(start_best[i], start_best[i + 1])  # starting at or after i
        return max(end_best[i] * start_best[i + 1] for i in range(n - 1))  # split between i and i + 1
