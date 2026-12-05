class Solution:
    def convertToTitle(self, columnNumber: int) -> str:
        res = []
        while columnNumber > 0:
            columnNumber -= 1  # shift 1..26 to 0..25, so that Z does not look like a zero digit
            columnNumber, letter = divmod(columnNumber, 26)
            res.append(chr(ord("A") + letter))
        return "".join(reversed(res))  # letters were produced lowest first
