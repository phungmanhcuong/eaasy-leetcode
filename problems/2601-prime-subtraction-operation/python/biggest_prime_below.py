class Solution:
    def primeSubOperation(self, nums: List[int]) -> bool:
        is_prime = [False, False] + [True] * 999
        for i in range(2, 32):
            if is_prime[i]:
                for j in range(i * i, 1001, i):
                    is_prime[j] = False
        prev = 0
        for x in nums:
            for p in range(x - prev - 1, 1, -1):  # the biggest prime that keeps x above prev
                if is_prime[p]:
                    x -= p
                    break
            if x <= prev:
                return False  # even without subtracting it is not bigger than the one before
            prev = x  # as small as possible leaves the most room for the rest
        return True
