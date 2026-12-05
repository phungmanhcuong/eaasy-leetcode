class Solution:
    def getSum(self, a: int, b: int) -> int:
        mask = 0xFFFFFFFF  # Python integers are unbounded: work in 32 bits explicitly
        a &= mask
        b &= mask
        while b:
            # sum without carries, and the carries moved one position left, both cut to 32 bits
            a, b = (a ^ b) & mask, ((a & b) << 1) & mask
        # values with bit 31 set are negative numbers in two's complement
        return a if a <= 0x7FFFFFFF else ~(a ^ mask)
