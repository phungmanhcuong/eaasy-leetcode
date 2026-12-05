class Solution:
    def maxTotalReward(self, rewardValues: List[int]) -> int:
        reach = {0}  # totals we can end up with
        for v in sorted(set(rewardValues)):  # increasing order; a value can never be taken twice
            reach |= {t + v for t in reach if t < v}  # only totals below v may take it
        return max(reach)
