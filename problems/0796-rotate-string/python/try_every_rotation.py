class Solution:
    def rotateString(self, s: str, goal: str) -> bool:
        if len(s) != len(goal):
            return False
        return any(s[shift:] + s[:shift] == goal for shift in range(len(s)))
