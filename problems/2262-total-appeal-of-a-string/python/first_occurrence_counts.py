class Solution:
    def appealSum(self, s: str) -> int:
        n = len(s)
        last = {}  # previous index of each letter
        total = 0
        for i, c in enumerate(s):
            total += (i - last.get(c, -1)) * (n - i)  # substrings where this copy is the first of its letter
            last[c] = i
        return total
