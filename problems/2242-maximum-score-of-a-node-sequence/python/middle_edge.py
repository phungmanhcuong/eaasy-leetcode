class Solution:
    def maximumScore(self, scores: List[int], edges: List[List[int]]) -> int:
        best = defaultdict(list)  # each node's 3 highest-scoring neighbours
        for a, b in edges:
            for u, v in ((a, b), (b, a)):
                best[u].append(v)
                best[u].sort(key=lambda x: -scores[x])
                del best[u][3:]  # the 3 best are enough to dodge the two other path nodes
        answer = -1
        for b, c in edges:  # the middle edge b-c
            for a in best[b]:
                for d in best[c]:
                    if a != c and d != b and a != d:  # four different nodes
                        answer = max(answer, scores[a] + scores[b] + scores[c] + scores[d])
        return answer
