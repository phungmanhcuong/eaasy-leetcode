class Solution:
    def findKthSmallest(self, coins: List[int], k: int) -> int:
        c = len(coins)
        terms = []  # (lcm, sign) for every non-empty subset of coins
        for mask in range(1, 1 << c):
            l = 1
            for i in range(c):
                if mask >> i & 1:
                    l = l * coins[i] // gcd(l, coins[i])
            terms.append((l, 1 if bin(mask).count("1") % 2 else -1))

        def count(x: int) -> int:
            """Amounts up to x that some coin can make (inclusion-exclusion)."""
            return sum(sign * (x // l) for l, sign in terms)

        lo, hi = 1, min(coins) * k  # the smallest coin times k is always enough
        while lo < hi:
            mid = (lo + hi) // 2
            if count(mid) >= k:
                hi = mid
            else:
                lo = mid + 1
        return lo
