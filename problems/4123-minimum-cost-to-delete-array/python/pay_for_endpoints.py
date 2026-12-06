class Solution:
    def minCost(self, nums: List[int]) -> int:
        cost = nums[0] + nums[-1]  # these two are always the ends of some block
        middle = sorted(nums[1:-1])
        for t in range(0, len(middle) - 1, 2):
            pair = middle[t] + middle[t + 1]
            if pair >= 0:
                break  # more ends would only cost more
            cost += pair  # one more block whose two ends are this pair
        return cost
