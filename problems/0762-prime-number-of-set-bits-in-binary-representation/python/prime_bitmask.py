class Solution:
    def countPrimeSetBits(self, left: int, right: int) -> int:
        # bit p of the mask is set exactly when p is prime (p = 2, 3, 5, 7, 11, 13, 17, 19)
        mask = sum(1 << p for p in (2, 3, 5, 7, 11, 13, 17, 19))
        count = 0
        for x in range(left, right + 1):
            bits = 0
            while x:
                x &= x - 1  # clear the lowest set bit
                bits += 1
            count += mask >> bits & 1
        return count
