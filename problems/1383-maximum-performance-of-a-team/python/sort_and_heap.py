class Solution:
    def maxPerformance(self, n: int, speed: List[int], efficiency: List[int], k: int) -> int:
        speeds = []  # the chosen speeds, smallest on top
        speed_sum = best = 0
        for eff, spd in sorted(zip(efficiency, speed), reverse=True):  # most efficient first
            heapq.heappush(speeds, spd)
            speed_sum += spd
            if len(speeds) > k:
                speed_sum -= heapq.heappop(speeds)  # keep only the k fastest
            # this engineer has the lowest efficiency in the team, so it sets the team's efficiency
            best = max(best, speed_sum * eff)
        return best % 1_000_000_007
