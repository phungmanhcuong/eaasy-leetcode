class Solution:
    def findPoisonedDuration(self, timeSeries: List[int], duration: int) -> int:
        total = 0
        poisoned_until = 0  # first second that is no longer poisoned
        for t in timeSeries:
            end = t + duration
            total += end - max(t, poisoned_until)  # only the seconds that are not already counted
            poisoned_until = end
        return total
