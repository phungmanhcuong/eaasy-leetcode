class Solution:
    def smallestChair(self, times: List[List[int]], targetFriend: int) -> int:
        free = []  # chairs given back, smallest first
        sitting = []  # (leave time, chair)
        next_new = 0  # chairs never used yet start here
        for f in sorted(range(len(times)), key=lambda i: times[i][0]):  # arrival times are all different
            arrive, leave = times[f]
            while sitting and sitting[0][0] <= arrive:
                heapq.heappush(free, heapq.heappop(sitting)[1])  # left by now (leaving at this moment counts)
            if free:
                chair = heapq.heappop(free)
            else:
                chair, next_new = next_new, next_new + 1
            if f == targetFriend:
                return chair
            heapq.heappush(sitting, (leave, chair))
