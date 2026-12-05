class MyCalendarTwo:
    def __init__(self):
        self.bookings = []  # every accepted event
        self.doubles = []  # regions covered by two events

    def book(self, startTime: int, endTime: int) -> bool:
        for start, end in self.doubles:
            if startTime < end and start < endTime:
                return False  # would be a third event on a double-booked region
        for start, end in self.bookings:
            if startTime < end and start < endTime:
                # the intersection with an existing event becomes double-booked
                self.doubles.append((max(startTime, start), min(endTime, end)))
        self.bookings.append((startTime, endTime))
        return True
