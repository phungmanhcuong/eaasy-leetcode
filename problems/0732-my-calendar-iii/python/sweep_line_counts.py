class MyCalendarThree:
    def __init__(self):
        self.delta = defaultdict(int)  # time -> change in the number of events

    def book(self, startTime: int, endTime: int) -> int:
        self.delta[startTime] += 1
        self.delta[endTime] -= 1
        active = best = 0
        for time in sorted(self.delta):  # sweep in time order
            active += self.delta[time]
            best = max(best, active)
        return best
