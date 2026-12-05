class Solution:
    def checkOnesSegment(self, s: str) -> bool:
        return "01" not in s  # a 1 after a 0 would start a second block of ones
