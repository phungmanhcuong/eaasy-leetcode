class Solution:
    def minChanges(self, nums: List[int], k: int) -> int:
        n = len(nums)
        diff = [0] * (k + 2)  # diff[x]: change in total cost when the target goes from x - 1 to x
        for i in range(n // 2):
            a, b = sorted((nums[i], nums[n - 1 - i]))
            d = b - a  # free target
            reach = max(b, k - a)  # biggest target one change can reach
            diff[0] += 1  # cost 1 everywhere ...
            diff[d] -= 1  # ... 0 at d ...
            diff[d + 1] += 1
            diff[reach + 1] += 1  # ... and 2 beyond reach
        best, cost = inf, 0
        for x in range(k + 1):
            cost += diff[x]
            best = min(best, cost)
        return best
