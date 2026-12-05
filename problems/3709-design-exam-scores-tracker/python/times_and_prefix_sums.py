class ExamTracker:
    def __init__(self):
        self.times = []  # increasing, as recorded
        self.totals = [0]  # totals[i]: sum of the first i scores

    def record(self, time: int, score: int) -> None:
        self.times.append(time)
        self.totals.append(self.totals[-1] + score)

    def totalScore(self, startTime: int, endTime: int) -> int:
        hi = bisect_right(self.times, endTime)  # records with time <= endTime
        lo = bisect_left(self.times, startTime)  # records before startTime
        return self.totals[hi] - self.totals[lo]
