class Solution:
    def minMaxWaitingTime(self, demand: List[int], fuel: List[int]) -> int:
        n = len(demand)
        prefix = list(accumulate(demand, initial=0))
        total = fuel[0] + fuel[1]

        @lru_cache(None)
        def go(i: int, f0: int, busy0: int, busy1: int):
            """(cars served from here on, smallest possible worst wait among them)."""
            if i == n:
                return 0, 0
            f1 = total - prefix[i] - f0  # the fuel used so far came from the two dispensers
            d = demand[i]
            best = (0, 0)  # no dispenser has enough fuel: the process stops
            for j, (fuel_j, wait, other) in enumerate(((f0, busy0, busy1), (f1, busy1, busy0))):
                if fuel_j < d:
                    continue
                left = max(0, other - wait)  # wait until the chosen dispenser is free
                cnt, worst = go(i + 1, f0 - d, d, left) if j == 0 else go(i + 1, f0, left, d)
                cand = (cnt + 1, max(wait, worst))
                if cand[0] > best[0] or (cand[0] == best[0] and cand[1] < best[1]):
                    best = cand  # more cars, then a smaller worst wait
            return best

        served, worst = go(0, fuel[0], 0, 0)
        return -1 if served == 0 else worst
