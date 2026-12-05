class Solution:
    VALUE = {"I": 1, "V": 5, "X": 10, "L": 50, "C": 100, "D": 500, "M": 1000}

    def romanToInt(self, s: str) -> int:
        total = 0
        for i, c in enumerate(s):
            cur = self.VALUE[c]
            # a symbol in front of a larger one is subtracted (IV, IX, XL, XC, CD, CM)
            if i + 1 < len(s) and cur < self.VALUE[s[i + 1]]:
                total -= cur
            else:
                total += cur
        return total
