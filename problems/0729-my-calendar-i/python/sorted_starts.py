class MyCalendar:
    def __init__(self):
        self.starts = []  # sorted start times of the disjoint bookings
        self.ends = []  # ends[i] belongs to starts[i]

    def book(self, startTime: int, endTime: int) -> bool:
        i = bisect_left(self.starts, startTime)  # the new booking would be inserted at position i
        if i > 0 and self.ends[i - 1] > startTime:
            return False  # the booking before is still running when the new one starts
        if i < len(self.starts) and self.starts[i] < endTime:
            return False  # the booking after starts before the new one ends
        self.starts.insert(i, startTime)
        self.ends.insert(i, endTime)
        return True
