class Solution:
    def convertTime(self, current: str, correct: str) -> int:
        def minutes(t: str) -> int:
            return int(t[:2]) * 60 + int(t[3:])

        diff = minutes(correct) - minutes(current)
        ops = 0
        for step in (60, 15, 5, 1):  # each step divides the one before
            ops += diff // step
            diff %= step
        return ops
