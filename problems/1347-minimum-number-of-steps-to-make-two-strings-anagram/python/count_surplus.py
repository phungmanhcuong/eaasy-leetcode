class Solution:
    def minSteps(self, s: str, t: str) -> int:
        # letters s has more of than t: t must change that many of its letters
        return sum((Counter(s) - Counter(t)).values())
