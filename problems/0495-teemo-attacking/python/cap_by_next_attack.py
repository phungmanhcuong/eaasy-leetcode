class Solution:
    def findPoisonedDuration(self, timeSeries: List[int], duration: int) -> int:
        total = duration  # nothing interrupts the last attack
        for cur, nxt in zip(timeSeries, timeSeries[1:]):
            # this attack's poison is cut short if the next attack comes before it runs out
            total += min(duration, nxt - cur)
        return total
