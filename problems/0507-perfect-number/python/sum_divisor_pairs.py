class Solution:
    def checkPerfectNumber(self, num: int) -> bool:
        if num <= 1:
            return False  # 1 has no positive divisor other than itself
        total = 1  # 1 divides everything; its partner num is excluded
        d = 2
        while d * d <= num:
            if num % d == 0:
                total += d
                if d != num // d:
                    total += num // d  # the partner divisor, unless d is the square root
            d += 1
        return total == num
