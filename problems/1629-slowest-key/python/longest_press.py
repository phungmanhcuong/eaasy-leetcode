class Solution:
    def slowestKey(self, releaseTimes: List[int], keysPressed: str) -> str:
        durations = [releaseTimes[0]] + [b - a for a, b in zip(releaseTimes, releaseTimes[1:])]
        return max(zip(durations, keysPressed))[1]  # longest press; on a tie the larger letter
