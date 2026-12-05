class Solution:
    def maxPower(self, s: str) -> int:
        best = run = 1
        for a, b in zip(s, s[1:]):
            run = run + 1 if a == b else 1  # continue the run or start a new one
            best = max(best, run)
        return best
