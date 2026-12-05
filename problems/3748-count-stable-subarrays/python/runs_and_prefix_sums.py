class Solution:
    def countStableSubarrays(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        n = len(nums)
        start, end = [0] * n, [0] * n  # where the non-decreasing run through j begins / ends
        pre = [0] * (n + 1)  # pre[j + 1]: sum over i <= j of (i - start[i] + 1)
        for j in range(n):
            start[j] = start[j - 1] if j and nums[j - 1] <= nums[j] else j
            pre[j + 1] = pre[j] + j - start[j] + 1
        for j in range(n - 1, -1, -1):
            end[j] = end[j + 1] if j + 1 < n and nums[j] <= nums[j + 1] else j
        res = []
        for l, r in queries:
            e = min(end[l], r)  # the part of l's run inside the query
            length = e - l + 1
            rest = pre[r + 1] - pre[e + 1] if e < r else 0  # later runs are whole inside
            res.append(length * (length + 1) // 2 + rest)  # l's part can only start from l onwards
        return res
