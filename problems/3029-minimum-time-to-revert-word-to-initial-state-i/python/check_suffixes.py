class Solution:
    def minimumTimeToInitialState(self, word: str, k: int) -> int:
        t = 1
        while t * k < len(word) and not word.startswith(word[t * k:]):
            t += 1  # what is left must be the start of the word
        return t
