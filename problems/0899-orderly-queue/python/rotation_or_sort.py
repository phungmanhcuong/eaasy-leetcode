class Solution:
    def orderlyQueue(self, s: str, k: int) -> str:
        if k >= 2:
            return "".join(sorted(s))  # with two movable letters every arrangement can be reached
        return min(s[i:] + s[:i] for i in range(len(s)))  # k = 1 only rotates
