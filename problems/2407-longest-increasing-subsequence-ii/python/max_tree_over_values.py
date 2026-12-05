class Solution:
    def lengthOfLIS(self, nums: List[int], k: int) -> int:
        size = 1
        while size <= max(nums):
            size *= 2
        tree = [0] * (2 * size)  # range maximum over values

        def query(lo: int, hi: int) -> int:  # max over values lo..hi
            res, l, r = 0, lo + size, hi + size + 1
            while l < r:
                if l & 1:
                    res = max(res, tree[l])
                    l += 1
                if r & 1:
                    r -= 1
                    res = max(res, tree[r])
                l //= 2
                r //= 2
            return res

        best = 0
        for x in nums:
            length = 1 + query(max(1, x - k), x - 1)  # extend the best chain ending just below x
            i = x + size
            tree[i] = max(tree[i], length)
            i //= 2
            while i:
                tree[i] = max(tree[2 * i], tree[2 * i + 1])
                i //= 2
            best = max(best, length)
        return best
