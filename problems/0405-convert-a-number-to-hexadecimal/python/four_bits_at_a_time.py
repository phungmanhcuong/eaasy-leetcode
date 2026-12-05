class Solution:
    def toHex(self, num: int) -> str:
        if num == 0:
            return "0"
        num &= 0xFFFFFFFF  # the 32-bit two's complement pattern as a non-negative number
        digits = "0123456789abcdef"
        res = []
        while num:
            res.append(digits[num & 15])  # the lowest four bits are one hexadecimal digit
            num >>= 4
        return "".join(reversed(res))
