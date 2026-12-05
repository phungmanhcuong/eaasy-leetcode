class Solution:
    def finishTime(self, n: int, edges: List[List[int]], baseTime: List[int]) -> int:
        children = [[] for _ in range(n)]
        for parent, child in edges:
            children[parent].append(child)
        order = [0]  # BFS order: parents before children
        for v in order:
            order.extend(children[v])
        finish = [0] * n
        for v in reversed(order):  # children before parents
            if not children[v]:
                finish[v] = baseTime[v]
            else:
                times = [finish[c] for c in children[v]]
                latest, earliest = max(times), min(times)
                finish[v] = latest + (latest - earliest) + baseTime[v]
        return finish[0]
