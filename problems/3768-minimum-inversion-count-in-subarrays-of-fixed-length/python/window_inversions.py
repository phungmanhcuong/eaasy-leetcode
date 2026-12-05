class Solution:
    def minInversionCount(self, nums: List[int], k: int) -> int:
        n = len(nums)
        sorted_vals = sorted(nums)
        rank = [bisect_left(sorted_vals, x) + 1 for x in nums]  # 1 + number of values smaller
        tree = [0] * (n + 1)

        def add(i: int, d: int) -> None:
            while i <= n:
                tree[i] += d
                i += i & -i

        def count_up_to(i: int) -> int:
            s = 0
            while i > 0:
                s += tree[i]
                i -= i & -i
            return s

        inv, best = 0, inf
        for i in range(n):
            if i >= k:  # first the left number leaves
                add(rank[i - k], -1)
                inv -= count_up_to(rank[i - k] - 1)  # it was bigger than these smaller ones after it
            in_window = min(i, k - 1)  # numbers in the window before adding nums[i]
            inv += in_window - count_up_to(rank[i])  # those bigger than the new number
            add(rank[i], 1)
            if i >= k - 1:
                best = min(best, inv)
        return best
