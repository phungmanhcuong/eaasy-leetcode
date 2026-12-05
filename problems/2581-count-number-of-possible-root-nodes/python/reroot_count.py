class Solution:
    def rootCount(self, edges: List[List[int]], guesses: List[List[int]], k: int) -> int:
        n = len(edges) + 1
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        guessed = set(map(tuple, guesses))  # (parent, child) pairs someone guessed
        parent = [-2] * n
        parent[0] = -1
        order = [0]
        correct = 0  # correct guesses with root 0
        for v in order:
            for u in adj[v]:
                if parent[u] == -2:
                    parent[u] = v
                    order.append(u)
                    correct += (v, u) in guessed
        score = [0] * n
        score[0] = correct
        for v in order[1:]:  # parents before children
            p = parent[v]
            score[v] = score[p] - ((p, v) in guessed) + ((v, p) in guessed)  # only edge p-v turns around
        return sum(1 for s in score if s >= k)
