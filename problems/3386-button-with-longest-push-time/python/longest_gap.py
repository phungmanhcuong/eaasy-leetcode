class Solution:
    def buttonWithLongestTime(self, events: List[List[int]]) -> int:
        best, longest = events[0][0], events[0][1]  # the first press starts at time 0
        for (_, prev), (button, t) in zip(events, events[1:]):
            if t - prev > longest or (t - prev == longest and button < best):
                best, longest = button, t - prev
        return best
