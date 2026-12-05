class Solution:
    def minCost(self, nums: List[int], x: int) -> int:
        n = len(nums)
        cheapest = nums[:]  # the cheapest price each type has had so far
        best = inf
        for k in range(n):  # k rotations in total
            for i in range(n):
                cheapest[i] = min(cheapest[i], nums[(i + k) % n])  # after k rotations type i costs this
            best = min(best, k * x + sum(cheapest))
        return best
