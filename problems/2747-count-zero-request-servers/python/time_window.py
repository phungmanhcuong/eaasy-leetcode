class Solution:
    def countServers(self, n: int, logs: List[List[int]], x: int, queries: List[int]) -> List[int]:
        by_time = sorted(logs, key=lambda e: e[1])
        count = Counter()  # requests per server inside the window
        busy = lo = hi = 0  # busy: servers with at least one request inside the window
        res = [0] * len(queries)
        for qi in sorted(range(len(queries)), key=lambda i: queries[i]):
            q = queries[qi]
            while hi < len(by_time) and by_time[hi][1] <= q:  # requests that entered the window
                server = by_time[hi][0]
                count[server] += 1
                busy += count[server] == 1
                hi += 1
            while lo < hi and by_time[lo][1] < q - x:  # requests that left the window
                server = by_time[lo][0]
                count[server] -= 1
                busy -= count[server] == 0
                lo += 1
            res[qi] = n - busy
        return res
