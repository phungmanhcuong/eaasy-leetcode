class Solution:
    def weightedSum(self, parent: List[int], nums: List[int]) -> int:
        n = len(parent)
        children = [[] for _ in range(n)]
        for i in range(1, n):
            children[parent[i]].append(i)  # a parent can have a larger label than its child
        depth = [0] * n
        depth[0] = 1
        order = [0]
        for v in order:  # BFS from the root
            for c in children[v]:
                depth[c] = depth[v] + 1
                order.append(c)
        height = max(depth)
        return sum(x * (height - d + 1) for x, d in zip(nums, depth))
