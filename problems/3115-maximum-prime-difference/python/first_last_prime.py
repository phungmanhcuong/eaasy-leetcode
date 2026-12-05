class Solution:
    def maximumPrimeDifference(self, nums: List[int]) -> int:
        def is_prime(x: int) -> bool:
            return x > 1 and all(x % d for d in range(2, isqrt(x) + 1))

        primes = [i for i, x in enumerate(nums) if is_prime(x)]
        return primes[-1] - primes[0]  # first prime to last prime
