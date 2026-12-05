class Solution:
    def longestIdealString(self, s: str, k: int) -> int:
        best = [0] * 26  # longest ideal subsequence ending with each letter
        for ch in s:
            c = ord(ch) - 97
            best[c] = 1 + max(best[max(0, c - k) : min(25, c + k) + 1])  # any letter within k can come right before
        return max(best)
