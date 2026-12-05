class Solution:
    def minimumTime(self, n: int, relations: List[List[int]], time: List[int]) -> int:
        nxt = defaultdict(list)
        waiting = [0] * n  # prerequisites not yet finished
        for a, b in relations:
            nxt[a - 1].append(b - 1)
            waiting[b - 1] += 1
        start = [0] * n  # the earliest start: when the last prerequisite finishes
        ready = deque(i for i in range(n) if waiting[i] == 0)
        answer = 0
        while ready:
            v = ready.popleft()
            finish = start[v] + time[v]
            answer = max(answer, finish)
            for u in nxt[v]:
                start[u] = max(start[u], finish)
                waiting[u] -= 1
                if waiting[u] == 0:
                    ready.append(u)
        return answer
