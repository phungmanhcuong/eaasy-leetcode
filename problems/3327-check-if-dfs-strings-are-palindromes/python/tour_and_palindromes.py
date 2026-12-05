class Solution:
    def findAnswer(self, parent: List[int], s: str) -> List[bool]:
        n = len(parent)
        children = [[] for _ in range(n)]
        for i in range(1, n):
            children[parent[i]].append(i)  # added in increasing order
        order, start, end = [], [0] * n, [0] * n  # the root's dfsStr, and each subtree's piece
        stack = [(0, 0)]  # (node, next child index)
        while stack:
            v, i = stack.pop()
            if i < len(children[v]):
                stack.append((v, i + 1))
                c = children[v][i]
                start[c] = len(order)
                stack.append((c, 0))
            else:
                end[v] = len(order)
                order.append(s[v])  # the node comes after its children
        t = "#" + "#".join(order) + "#"
        rad = [0] * len(t)  # Manacher: largest k with t[c-k..c+k] a palindrome
        l, r = 0, -1
        for i in range(len(t)):
            k = 0 if i > r else min(rad[l + r - i], r - i)
            while i - k - 1 >= 0 and i + k + 1 < len(t) and t[i - k - 1] == t[i + k + 1]:
                k += 1
            rad[i] = k
            if i + k > r:
                l, r = i - k, i + k
        return [rad[start[v] + end[v] + 1] >= end[v] - start[v] + 1 for v in range(n)]  # piece is a palindrome
