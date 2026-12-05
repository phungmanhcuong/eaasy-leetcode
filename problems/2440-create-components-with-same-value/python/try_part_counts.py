class Solution:
    def componentValue(self, nums: List[int], edges: List[List[int]]) -> int:
        n = len(nums)
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        parent = [-2] * n
        parent[0] = -1
        order = [0]  # parents before children
        for v in order:
            for u in adj[v]:
                if parent[u] == -2:
                    parent[u] = v
                    order.append(u)
        total = sum(nums)
        for parts in range(n, 1, -1):  # more parts means more deleted edges
            if total % parts:
                continue
            target = total // parts
            piece = nums[:]
            ok = True
            for v in reversed(order[1:]):  # children before parents
                if piece[v] > target:
                    ok = False  # this piece is already too heavy
                    break
                if piece[v] < target:
                    piece[parent[v]] += piece[v]  # not done yet: it joins its parent's piece
                # piece == target: cut the edge above v
            if ok and piece[0] == target:
                return parts - 1
        return 0
