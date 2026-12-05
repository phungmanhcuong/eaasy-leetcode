class Solution:
    def assignTasks(self, servers: List[int], tasks: List[int]) -> List[int]:
        free = [(w, i) for i, w in enumerate(servers)]  # lightest first, then smaller index
        heapq.heapify(free)
        busy = []  # (free time, weight, index): soonest free first
        res = []
        time = 0
        for j, length in enumerate(tasks):
            time = max(time, j)  # task j arrives at second j
            if not free:
                time = max(time, busy[0][0])  # wait for the first server to finish
            while busy and busy[0][0] <= time:
                _, w, i = heapq.heappop(busy)
                heapq.heappush(free, (w, i))
            w, i = heapq.heappop(free)
            res.append(i)
            heapq.heappush(busy, (time + length, w, i))
        return res
