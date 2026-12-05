class Solution:
    def lengthOfLastWord(self, s: str) -> int:
        return len(s.split()[-1])  # split() without arguments drops all runs of whitespace
