class Solution:
    def maxEvents(self, events: List[List[int]]) -> int:
        events = sorted(events)
        ends = []  # end days of the events open today
        attended = i = 0
        day = 0
        while i < len(events) or ends:
            if not ends:
                day = max(day + 1, events[i][0])  # skip days with nothing to do
            else:
                day += 1
            while i < len(events) and events[i][0] == day:
                heapq.heappush(ends, events[i][1])  # events starting today
                i += 1
            while ends and ends[0] < day:
                heapq.heappop(ends)  # already over
            if ends:
                heapq.heappop(ends)  # attend the event that ends soonest
                attended += 1
        return attended
