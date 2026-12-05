class Solution:
    def wordPattern(self, pattern: str, s: str) -> bool:
        words = s.split()
        if len(words) != len(pattern):
            return False
        # replace each item by the index of its first occurrence: "abba" -> [0, 1, 1, 0]
        return [pattern.index(c) for c in pattern] == [words.index(w) for w in words]
