class Solution:
    def minimumOperationsToMakeEqual(self, x: int, y: int) -> int:
        if x <= y:
            return y - x  # dividing only makes it smaller
        limit = x + 11  # going higher than this never helps
        dist = {x: 0}
        queue = deque([x])
        while queue:
            v = queue.popleft()
            if v == y:
                return dist[v]
            moves = [v - 1, v + 1] + ([v // 11] if v % 11 == 0 else []) + ([v // 5] if v % 5 == 0 else [])
            for u in moves:
                if 0 <= u <= limit and u not in dist:
                    dist[u] = dist[v] + 1
                    queue.append(u)
        return -1  # never reached
