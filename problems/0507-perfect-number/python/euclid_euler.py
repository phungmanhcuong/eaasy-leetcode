class Solution:
    def checkPerfectNumber(self, num: int) -> bool:
        # 2^p - 1 is prime for p = 2, 3, 5, 7, 13 (the next, p = 17, gives a number above 10^8)
        return num in {(1 << (p - 1)) * ((1 << p) - 1) for p in (2, 3, 5, 7, 13)}  # 6, 28, 496, 8128, 33550336
