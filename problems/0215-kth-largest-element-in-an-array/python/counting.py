class Solution:
    def findKthLargest(self, nums: List[int], k: int) -> int:
        offset = 10000  # values lie in [-10^4, 10^4]
        count = [0] * (2 * offset + 1)
        for x in nums:
            count[x + offset] += 1
        for v in range(2 * offset, -1, -1):  # from the largest value downwards
            k -= count[v]
            if k <= 0:
                return v - offset
        return -1  # not reached for a valid k
