class Solution:
    def countHighestScoreNodes(self, parents: List[int]) -> int:
        n = len(parents)
        children = defaultdict(list)
        for i in range(1, n):
            children[parents[i]].append(i)
        size = [1] * n
        order = [0]  # parents before children; read backwards for children first
        for v in order:
            order.extend(children[v])
        for v in reversed(order):
            for c in children[v]:
                size[v] += size[c]
        scores = []
        for v in range(n):
            s = n - size[v] or 1  # the part above v (absent for the root)
            for c in children[v]:
                s *= size[c]  # each child's subtree is one part
            scores.append(s)
        return scores.count(max(scores))
