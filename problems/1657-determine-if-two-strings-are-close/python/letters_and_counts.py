class Solution:
    def closeStrings(self, word1: str, word2: str) -> bool:
        a, b = Counter(word1), Counter(word2)
        # same letters (no letter can appear from nowhere) and the same counts in some order
        return set(a) == set(b) and sorted(a.values()) == sorted(b.values())
