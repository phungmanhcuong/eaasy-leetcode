class Solution:
    def unmarkedSumArray(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        n = len(nums)
        order = sorted(range(n), key=lambda i: (nums[i], i))  # smallest first, then lower index
        marked = [False] * n
        unmarked = sum(nums)
        p = 0  # next candidate in sorted order
        res = []
        for idx, k in queries:
            if not marked[idx]:
                marked[idx] = True
                unmarked -= nums[idx]
            while k > 0 and p < n:
                i = order[p]
                p += 1
                if not marked[i]:  # the smallest unmarked number
                    marked[i] = True
                    unmarked -= nums[i]
                    k -= 1
            res.append(unmarked)
        return res
