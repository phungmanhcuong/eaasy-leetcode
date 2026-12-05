class Solution:
    def angleClock(self, hour: int, minutes: int) -> float:
        minute_hand = minutes * 6.0  # 360 degrees / 60 minutes
        hour_hand = (hour % 12) * 30.0 + minutes * 0.5  # 30 per hour, and it creeps 0.5 per minute
        diff = abs(hour_hand - minute_hand)
        return min(diff, 360 - diff)  # the smaller way round
