class Solution:
    def firstUniqChar(self, s: str) -> int:
        first = {}  # letter -> index of its only occurrence, or -1 once it has repeated
        for i, c in enumerate(s):
            first[c] = -1 if c in first else i
        singles = [i for i in first.values() if i >= 0]
        return min(singles) if singles else -1
