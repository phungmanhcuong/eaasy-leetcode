class Solution:
    def rotateString(self, s: str, goal: str) -> bool:
        # every rotation of s is a window of length n in s + s, and nothing else of that length is
        return len(s) == len(goal) and goal in s + s
