class Solution:
    def minOperations(self, nums: List[int]) -> int:
        limit = 100_100  # the next prime after 10^5 is 100003
        is_prime = [True] * (limit + 1)
        is_prime[0] = is_prime[1] = False
        for i in range(2, isqrt(limit) + 1):
            if is_prime[i]:
                is_prime[i * i::i] = [False] * len(range(i * i, limit + 1, i))
        ops = 0
        for i, x in enumerate(nums):
            want = i % 2 == 0  # even index: prime; odd index: not prime
            y = x
            while is_prime[y] != want:
                y += 1
            ops += y - x
        return ops
