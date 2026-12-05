class Solution:
    def maxOperations(self, s: str) -> int:
        ones = ops = 0  # ones: 1s seen so far
        for i, c in enumerate(s):
            if c == "1":
                ones += 1
            elif i > 0 and s[i - 1] == "1":
                ops += ones  # a new block of 0s: every 1 before it will jump over it once
        return ops
