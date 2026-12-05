class Solution:
    def sumAndMultiply(self, n: int) -> int:
        digits = str(n).replace("0", "")  # the non-zero digits, joined
        return int(digits or "0") * sum(map(int, digits))
