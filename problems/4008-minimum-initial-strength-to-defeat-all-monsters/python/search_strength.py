class Solution:
    def minInitialStrength(self, monsters: List[int], boosts: List[List[int]]) -> int:
        n = len(monsters)
        diff = [0] * (n + 1)
        for l, r, v in boosts:
            diff[l] += v
            diff[r + 1] -= v  # difference array
        bonus = list(accumulate(diff))

        def wins(strength: int) -> bool:
            for m, b in zip(monsters, bonus):
                if strength + b < m:
                    return False
                strength = max(0, strength - m)  # the bonus is not spent
            return True

        lo, hi = 0, sum(monsters)  # hi is enough even without any bonus
        while lo < hi:
            mid = (lo + hi) // 2
            if wins(mid):
                hi = mid
            else:
                lo = mid + 1
        return lo
