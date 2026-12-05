class Solution:
    def mergeStones(self, stones: List[int], k: int) -> int:
        n = len(stones)
        if (n - 1) % (k - 1):
            return -1
        prefix = list(accumulate(stones, initial=0))

        @cache
        def solve(i: int, j: int, piles: int) -> float:
            """Cheapest way to turn stones[i..j] into exactly `piles` piles (inf if impossible)."""
            if i == j:
                return 0 if piles == 1 else inf
            if piles == 1:
                return solve(i, j, k) + prefix[j + 1] - prefix[i]  # first reach k piles, then merge them
            # the first pile is made of [i..mid], the others of the rest
            return min(solve(i, mid, 1) + solve(mid + 1, j, piles - 1) for mid in range(i, j))

        return solve(0, n - 1, 1)
