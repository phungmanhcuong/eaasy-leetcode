class Solution:
    def checkPrimeFrequency(self, nums: List[int]) -> bool:
        def is_prime(c: int) -> bool:
            return c >= 2 and all(c % d for d in range(2, int(c ** 0.5) + 1))

        return any(is_prime(c) for c in Counter(nums).values())
