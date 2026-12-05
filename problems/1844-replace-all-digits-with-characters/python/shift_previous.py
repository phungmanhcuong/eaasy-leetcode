class Solution:
    def replaceDigits(self, s: str) -> str:
        c = list(s)
        for i in range(1, len(c), 2):
            c[i] = chr(ord(c[i - 1]) + int(c[i]))  # the letter before, moved forward by the digit
        return "".join(c)
