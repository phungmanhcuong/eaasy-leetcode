class Solution:
    def checkAlmostEquivalent(self, word1: str, word2: str) -> bool:
        a, b = Counter(word1), Counter(word2)
        return all(abs(a[c] - b[c]) <= 3 for c in set(word1) | set(word2))
