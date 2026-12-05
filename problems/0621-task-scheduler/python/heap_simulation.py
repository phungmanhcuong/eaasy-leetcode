class Solution:
    def leastInterval(self, tasks: List[str], n: int) -> int:
        ready = [-c for c in Counter(tasks).values()]  # remaining copies per type, as a max-heap
        heapify(ready)
        cooling = deque()  # (remaining copies, time when available again)
        time = 0
        while ready or cooling:
            time += 1
            if ready:
                left = -heappop(ready) - 1  # run the type with the most copies left
                if left:
                    cooling.append((left, time + n))
            if cooling and cooling[0][1] == time:
                heappush(ready, -cooling.popleft()[0])  # its cooldown ends with this time unit
        return time
