class Solution:
    def busiestServers(self, k: int, arrival: List[int], load: List[int]) -> List[int]:
        free = list(range(k))  # free servers, kept sorted
        busy = []  # (finish time, server)
        handled = [0] * k
        for i, (now, length) in enumerate(zip(arrival, load)):
            while busy and busy[0][0] <= now:
                insort(free, heapq.heappop(busy)[1])  # finished: free again
            if not free:
                continue  # every server is busy: the request is dropped
            j = bisect_left(free, i % k)  # the first free server from i % k on ...
            if j == len(free):
                j = 0  # ... wrapping around to the start
            s = free.pop(j)
            heapq.heappush(busy, (now + length, s))
            handled[s] += 1
        most = max(handled)
        return [s for s in range(k) if handled[s] == most]
