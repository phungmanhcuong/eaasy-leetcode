class Solution:
    def minTravelTime(self, l: int, n: int, k: int, position: List[int], time: List[int]) -> int:
        pre = [0, *accumulate(time)]  # prefix sums of time
        # best[(j, p, m)]: least time up to kept sign j, previous kept sign p (p = j for the first), m merges
        best = {(0, 0, 0): 0}
        for j in range(n - 1):
            for p in range(j + 1):
                speed = time[0] if j == 0 else pre[j + 1] - pre[p + 1]  # times from p + 1 to j add up
                for m in range(k + 1):
                    cur = best.get((j, p, m))
                    if cur is None:
                        continue
                    nx = j + 1
                    while nx < n and m + (nx - j - 1) <= k:  # merge every sign in between
                        key = (nx, j, m + nx - j - 1)
                        cost = cur + (position[nx] - position[j]) * speed
                        if cost < best.get(key, inf):
                            best[key] = cost
                        nx += 1
        return min(v for (j, p, m), v in best.items() if j == n - 1 and m == k)  # exactly k merges
