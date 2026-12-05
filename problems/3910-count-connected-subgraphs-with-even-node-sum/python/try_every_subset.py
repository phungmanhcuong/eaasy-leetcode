class Solution:
    def evenSumSubgraphs(self, nums: List[int], edges: List[List[int]]) -> int:
        n = len(nums)
        adj = [0] * n  # neighbours of each node as a bitmask
        for a, b in edges:
            adj[a] |= 1 << b
            adj[b] |= 1 << a
        count = 0
        for s in range(1, 1 << n):
            if sum(nums[i] for i in range(n) if s >> i & 1) % 2:
                continue
            seen = frontier = s & -s  # start from the lowest node in s
            while frontier:
                nxt = 0
                for i in range(n):
                    if frontier >> i & 1:
                        nxt |= adj[i]
                nxt &= s & ~seen  # only nodes inside s, not seen yet
                seen |= nxt
                frontier = nxt
            count += seen == s  # connected and even
        return count
