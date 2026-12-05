class Solution:
    def diagonalPrime(self, nums: List[List[int]]) -> int:
        def is_prime(x: int) -> bool:
            return x > 1 and all(x % d for d in range(2, isqrt(x) + 1))

        n = len(nums)
        values = {nums[i][i] for i in range(n)} | {nums[i][n - 1 - i] for i in range(n)}  # both diagonals
        return max((x for x in values if is_prime(x)), default=0)
