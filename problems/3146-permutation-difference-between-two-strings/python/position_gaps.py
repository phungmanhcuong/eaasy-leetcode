class Solution:
    def findPermutationDifference(self, s: str, t: str) -> int:
        where = {c: i for i, c in enumerate(s)}
        return sum(abs(i - where[c]) for i, c in enumerate(t))  # how far each letter moved
