class Solution:
    def carPooling(self, trips: List[List[int]], capacity: int) -> bool:
        events = []
        for passengers, start, end in trips:
            events.append((start, passengers))  # board
            events.append((end, -passengers))  # leave
        load = 0
        for _, change in sorted(events):  # at the same position the negative changes (leaving) come first
            load += change
            if load > capacity:
                return False
        return True
