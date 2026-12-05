class MyCalendarTwo:
    def __init__(self):
        self.delta = defaultdict(int)  # time -> change in the number of events

    def book(self, startTime: int, endTime: int) -> bool:
        self.delta[startTime] += 1
        self.delta[endTime] -= 1
        active = 0
        for time in sorted(self.delta):  # sweep in time order
            active += self.delta[time]
            if active >= 3:
                # undo the tentative booking
                self.delta[startTime] -= 1
                self.delta[endTime] += 1
                return False
        return True
