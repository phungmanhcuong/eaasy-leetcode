class Solution:
    def minOperations(self, s: str) -> int:
        diff = sum(int(c) != i % 2 for i, c in enumerate(s))  # positions that differ from 0101...
        return min(diff, len(s) - diff)  # the pattern 1010... differs everywhere else
