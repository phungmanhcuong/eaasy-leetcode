class Solution:
    def pathExistenceQueries(self, n: int, nums: List[int], maxDiff: int, queries: List[List[int]]) -> List[int]:
        order = sorted(range(n), key=lambda i: nums[i])
        pos = [0] * n  # where each node sits in sorted order
        for i, node in enumerate(order):
            pos[node] = i
        val = [nums[i] for i in order]
        far = [0] * n  # the furthest place one step can reach
        j = 0
        for i in range(n):
            j = max(j, i)
            while j + 1 < n and val[j + 1] - val[i] <= maxDiff:
                j += 1
            far[i] = j
        up = [far]  # up[lv][i]: furthest place after 2^lv steps
        while (1 << (len(up) - 1)) < n:
            prev = up[-1]
            up.append([prev[prev[i]] for i in range(n)])
        res = []
        for u, v in queries:
            if u == v:
                res.append(0)
                continue
            a, b = sorted((pos[u], pos[v]))
            if up[-1][a] < b:
                res.append(-1)  # even endless steps cannot reach it
                continue
            steps = 0
            for lv in range(len(up) - 1, -1, -1):
                if up[lv][a] < b:  # still short: take these 2^lv steps
                    a = up[lv][a]
                    steps += 1 << lv
            res.append(steps + 1)  # one more step lands on b
        return res
