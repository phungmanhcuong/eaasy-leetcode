class Solution:
    def maxScore(self, parent: List[int], op: List[int], score: List[int]) -> int:
        n = len(parent)
        children = [[] for _ in range(n)]
        for i in range(1, n):
            children[parent[i]].append(i)
        order = [0]  # BFS order: parents before children
        for v in order:
            order.extend(children[v])
        best = [0] * n  # best sum inside v's subtree when nothing above wipes it
        for v in reversed(order):
            kids = [best[c] for c in children[v]]
            total = score[v] + sum(kids)
            if kids:
                worst = min(kids)  # the child subtree we would most like to wipe
                if op[v] == 1 or worst < 0:
                    total -= worst  # op 1 must wipe one; op 0 only wipes if it helps
            best[v] = total
        return best[0]
