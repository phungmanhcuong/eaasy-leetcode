class Solution:
    def addMinimum(self, word: str) -> int:
        blocks = 1 + sum(1 for a, b in zip(word, word[1:]) if b <= a)  # each drop starts a new "abc"
        return 3 * blocks - len(word)  # fill every block up to "abc"
