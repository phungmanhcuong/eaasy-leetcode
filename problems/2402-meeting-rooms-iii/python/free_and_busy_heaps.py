class Solution:
    def mostBooked(self, n: int, meetings: List[List[int]]) -> int:
        free = list(range(n))  # free rooms, smallest number first
        busy = []  # (end time, room)
        count = [0] * n
        for start, end in sorted(meetings):  # in order of start time
            while busy and busy[0][0] <= start:
                heapq.heappush(free, heapq.heappop(busy)[1])  # these rooms are done by now
            if free:
                room = heapq.heappop(free)
                heapq.heappush(busy, (end, room))
            else:
                done, room = heapq.heappop(busy)  # wait for the room that frees up first
                heapq.heappush(busy, (done + end - start, room))  # same length, shifted later
            count[room] += 1
        return count.index(max(count))  # smallest room on ties
