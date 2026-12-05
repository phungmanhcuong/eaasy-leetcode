class Solution:
    def possibleStringCount(self, word: str) -> int:
        return 1 + sum(1 for a, b in zip(word, word[1:]) if a == b)  # each extra copy could be the slip
