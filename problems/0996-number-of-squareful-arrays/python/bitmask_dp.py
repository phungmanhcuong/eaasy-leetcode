class Solution:
    def numSquarefulPerms(self, nums: List[int]) -> int:
        n = len(nums)
        # may nums[i] and nums[j] be neighbours
        ok = [[i != j and isqrt(x + y) ** 2 == x + y for j, y in enumerate(nums)] for i, x in enumerate(nums)]
        paths = [[0] * n for _ in range(1 << n)]  # paths[mask][last]: orderings of mask's indices ending at last
        for i in range(n):
            paths[1 << i][i] = 1
        for mask in range(1, 1 << n):
            for last in range(n):
                if paths[mask][last]:
                    for nxt in range(n):
                        if not mask >> nxt & 1 and ok[last][nxt]:
                            paths[mask | 1 << nxt][nxt] += paths[mask][last]
        total = sum(paths[-1])
        # index orderings that differ only by swapping equal values are the same array
        for m in Counter(nums).values():
            total //= math.factorial(m)
        return total
