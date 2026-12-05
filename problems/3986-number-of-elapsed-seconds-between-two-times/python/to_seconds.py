class Solution:
    def secondsBetweenTimes(self, startTime: str, endTime: str) -> int:
        def seconds(t: str) -> int:  # "HH:MM:SS" -> seconds since midnight
            h, m, s = map(int, t.split(":"))
            return h * 3600 + m * 60 + s

        return seconds(endTime) - seconds(startTime)
