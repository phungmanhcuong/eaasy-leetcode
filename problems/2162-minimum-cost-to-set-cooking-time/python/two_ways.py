class Solution:
    def minCostSetTime(self, startAt: int, moveCost: int, pushCost: int, targetSeconds: int) -> int:
        def cost(minutes: int, seconds: int) -> float:
            if not (0 <= minutes <= 99 and seconds <= 99):
                return inf  # cannot be typed in 4 digits
            total, finger = 0, startAt
            for c in str(minutes * 100 + seconds):  # no leading zeros needed
                if int(c) != finger:
                    total += moveCost
                    finger = int(c)
                total += pushCost
            return total

        m, s = divmod(targetSeconds, 60)
        return min(cost(m, s), cost(m - 1, s + 60))  # e.g. 1:16 can also be typed as 0:76
