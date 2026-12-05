class Solution:
    def findLUSlength(self, a: str, b: str) -> int:
        if a == b:
            return -1  # every subsequence of one is a subsequence of the other
        return max(len(a), len(b))  # the longer string cannot be a subsequence of the other
