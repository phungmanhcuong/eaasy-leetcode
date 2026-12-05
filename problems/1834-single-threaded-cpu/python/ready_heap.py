class Solution:
    def getOrder(self, tasks: List[List[int]]) -> List[int]:
        by_arrival = sorted(range(len(tasks)), key=lambda i: tasks[i][0])
        ready = []  # (processing time, index): shortest first, then the smaller index
        order = []
        time = nxt = 0
        while len(order) < len(tasks):
            if not ready and time < tasks[by_arrival[nxt]][0]:
                time = tasks[by_arrival[nxt]][0]  # nothing waiting: the CPU idles until the next arrival
            while nxt < len(tasks) and tasks[by_arrival[nxt]][0] <= time:
                i = by_arrival[nxt]
                heapq.heappush(ready, (tasks[i][1], i))
                nxt += 1
            length, i = heapq.heappop(ready)
            order.append(i)
            time += length
        return order
