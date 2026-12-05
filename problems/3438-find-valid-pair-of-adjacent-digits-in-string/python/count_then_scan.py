class Solution:
    def findValidPair(self, s: str) -> str:
        count = Counter(s)
        for a, b in zip(s, s[1:]):
            if a != b and count[a] == int(a) and count[b] == int(b):
                return a + b
        return ""
