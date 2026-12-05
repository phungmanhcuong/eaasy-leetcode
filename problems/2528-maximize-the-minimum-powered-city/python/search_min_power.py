class Solution:
    def maxPower(self, stations: List[int], r: int, k: int) -> int:
        n = len(stations)
        prefix = list(accumulate(stations, initial=0))
        power = [prefix[min(n, i + r + 1)] - prefix[max(0, i - r)] for i in range(n)]  # existing stations

        def reach(target: int) -> bool:
            end_add = [0] * (n + 1)  # added power that stops counting at this city
            added, left = 0, k
            for i in range(n):
                added -= end_add[i]
                have = power[i] + added
                if have < target:
                    need = target - have
                    if need > left:
                        return False
                    left -= need
                    added += need  # stations at i + r cover cities i .. i + 2r
                    end_add[min(n, i + 2 * r + 1)] += need
            return True

        lo, hi = 0, max(power) + k
        while lo < hi:  # the largest minimum power we can reach
            mid = (lo + hi + 1) // 2
            if reach(mid):
                lo = mid
            else:
                hi = mid - 1
        return lo
