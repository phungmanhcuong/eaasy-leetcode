class Solution:
    def maxStarSum(self, vals: List[int], edges: List[List[int]], k: int) -> int:
        gain = defaultdict(list)  # positive neighbour values of each node
        for a, b in edges:
            if vals[b] > 0:
                gain[a].append(vals[b])
            if vals[a] > 0:
                gain[b].append(vals[a])
        return max(vals[v] + sum(sorted(gain[v], reverse=True)[:k]) for v in range(len(vals)))  # only helpful ones
