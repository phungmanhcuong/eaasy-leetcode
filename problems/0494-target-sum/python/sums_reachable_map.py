class Solution:
    def findTargetSumWays(self, nums: List[int], target: int) -> int:
        ways = {0: 1}  # running total -> number of sign choices that give it
        for x in nums:
            nxt = defaultdict(int)
            for total, count in ways.items():
                nxt[total + x] += count
                nxt[total - x] += count
            ways = nxt
        return ways.get(target, 0)
