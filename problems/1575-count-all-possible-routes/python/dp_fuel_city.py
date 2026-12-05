class Solution:
    def countRoutes(self, locations: List[int], start: int, finish: int, fuel: int) -> int:
        mod = 1_000_000_007
        n = len(locations)
        ways = [[0] * n for _ in range(fuel + 1)]  # ways[f][c]: routes from city c to finish with at most f fuel
        for f in range(fuel + 1):
            for c in range(n):
                count = 1 if c == finish else 0  # stopping here is one route
                for nxt in range(n):
                    cost = abs(locations[c] - locations[nxt])
                    if nxt != c and cost <= f:
                        count += ways[f - cost][nxt]  # drive to `nxt`, then continue from there
                ways[f][c] = count % mod
        return ways[fuel][start]
