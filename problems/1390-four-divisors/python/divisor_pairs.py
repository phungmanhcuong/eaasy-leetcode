class Solution:
    def sumFourDivisors(self, nums: List[int]) -> int:
        total = 0
        for x in nums:
            divisors = set()
            d = 1
            while d * d <= x and len(divisors) <= 4:
                if x % d == 0:
                    divisors.update((d, x // d))  # d and x / d come as a pair
                d += 1
            if len(divisors) == 4:
                total += sum(divisors)
        return total
