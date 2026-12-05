class Solution:
    def maxSum(self, nums: List[int], k: int) -> int:
        count = [sum(x >> b & 1 for x in nums) for b in range(31)]  # how many numbers have each bit
        total = 0
        for _ in range(k):
            v = 0
            for b in range(31):
                if count[b]:
                    count[b] -= 1
                    v |= 1 << b  # this number takes every bit still available
            total += v * v
        return total % 1_000_000_007
