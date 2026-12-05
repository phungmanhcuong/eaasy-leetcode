class Solution:
    def longestBalanced(self, s: str) -> int:
        best = 0
        for i in range(len(s)):
            count = [0] * 26
            distinct = top = 0
            for j in range(i, len(s)):
                c = ord(s[j]) - 97
                distinct += count[c] == 0
                count[c] += 1
                top = max(top, count[c])
                if top * distinct == j - i + 1:  # every letter appears top times
                    best = max(best, j - i + 1)
        return best
