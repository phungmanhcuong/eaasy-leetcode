class Solution:
    def maxFreeTime(self, eventTime: int, k: int, startTime: List[int], endTime: List[int]) -> int:
        ends = [0] + endTime
        starts = startTime + [eventTime]
        gap = [s - e for s, e in zip(starts, ends)]  # free time before each meeting, and after the last
        window = best = 0
        for i, g in enumerate(gap):
            window += g
            if i >= k + 1:
                window -= gap[i - k - 1]  # keep exactly k + 1 gaps
            best = max(best, window)
        return best
