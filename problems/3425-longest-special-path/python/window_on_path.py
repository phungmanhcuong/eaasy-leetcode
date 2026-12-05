class Solution:
    def longestSpecialPath(self, edges: List[List[int]], nums: List[int]) -> List[int]:
        n = len(nums)
        adj = defaultdict(list)
        for a, b, w in edges:
            adj[a].append((b, w))
            adj[b].append((a, w))
        last = {}  # last path position of each value
        dist = [0] * (n + 1)  # dist[d]: distance from the root to the path node at depth d
        best = (-1, 0)  # (length, -nodes): bigger is better
        stack = [(0, -1, 0, 0, 0)]  # (node, parent, depth, window start, distance from root)
        while stack:
            v, parent, d, start, far = stack.pop()
            if v < 0:  # leaving: restore the value's previous position
                value, saved = parent, d
                if saved is None:
                    del last[value]
                else:
                    last[value] = saved
                continue
            dist[d] = far
            start = max(start, last.get(nums[v], -1) + 1)  # the window cannot hold the value twice
            top = bisect_right(dist, dist[start], start, d + 1) - 1  # skip zero-length edges at the top
            best = max(best, (far - dist[start], -(d - top + 1)))
            stack.append((-1, nums[v], last.get(nums[v]), 0, 0))
            last[nums[v]] = d
            for u, w in adj[v]:
                if u != parent:
                    stack.append((u, v, d + 1, start, far + w))
        return [best[0], -best[1]]
