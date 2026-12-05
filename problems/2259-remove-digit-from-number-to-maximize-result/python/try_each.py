class Solution:
    def removeDigit(self, number: str, digit: str) -> str:
        # same length, so comparing as text is the same as comparing as numbers
        return max(number[:i] + number[i + 1 :] for i, c in enumerate(number) if c == digit)
