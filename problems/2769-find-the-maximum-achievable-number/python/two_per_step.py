class Solution:
    def theMaximumAchievableX(self, num: int, t: int) -> int:
        return num + 2 * t  # each step closes the gap by 2
