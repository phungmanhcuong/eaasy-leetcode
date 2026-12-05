class Solution:
    VALUE = {"I": 1, "V": 5, "X": 10, "L": 50, "C": 100, "D": 500, "M": 1000}

    def romanToInt(self, s: str) -> int:
        total = 0
        largest = 0  # the largest symbol value seen so far, coming from the right
        for c in reversed(s):
            val = self.VALUE[c]
            if val < largest:
                total -= val
            else:
                total += val
                largest = val
        return total
