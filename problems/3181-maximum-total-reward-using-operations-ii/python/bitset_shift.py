class Solution:
    def maxTotalReward(self, rewardValues: List[int]) -> int:
        reach = 1  # bit t set: total t can be reached (Python integers work as a bitset)
        for v in sorted(set(rewardValues)):
            low = reach & ((1 << v) - 1)  # the reachable totals below v
            reach |= low << v  # each of them can take v
        return reach.bit_length() - 1  # the highest reachable total
