class Solution:
    def isSumEqual(self, firstWord: str, secondWord: str, targetWord: str) -> bool:
        def value(w: str) -> int:
            return int("".join(str(ord(c) - 97) for c in w))  # each letter is a digit: a = 0, b = 1, ...

        return value(firstWord) + value(secondWord) == value(targetWord)
