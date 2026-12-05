class Solution:
    def minimumMoves(self, nums: List[int], k: int, maxChanges: int) -> int:
        n = len(nums)
        near = 0  # longest run of ones, up to 3: costs 0, 1, 1 for Alice in the middle
        for i in range(n):
            run = 0
            while i + run < n and run < 3 and nums[i + run] == 1:
                run += 1
            near = max(near, run)
        near = min(near, k)
        if maxChanges >= k - near:
            return max(near - 1, 0) + 2 * (k - near)  # nearby ones, then made-up ones at 2 each
        pos = [i for i, v in enumerate(nums) if v == 1]  # where the real ones are
        need = k - maxChanges  # real ones we must walk over
        pre = [0]
        for p in pos:
            pre.append(pre[-1] + p)
        best = inf
        for l in range(len(pos) - need + 1):  # a block of neighbouring ones, Alice at its median
            r = l + need - 1
            mid = (l + r) // 2
            m = pos[mid]
            cost = m * (mid - l) - (pre[mid] - pre[l]) + (pre[r + 1] - pre[mid + 1]) - m * (r - mid)
            best = min(best, cost)
        return best + 2 * maxChanges
