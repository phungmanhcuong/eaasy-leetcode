class Solution:
    def beautifulSplits(self, nums: List[int]) -> int:
        n = len(nums)
        z = [0] * n  # z[i]: common prefix length of nums and nums[i:]
        l = r = 0
        for i in range(1, n):
            if i < r:
                z[i] = min(r - i, z[i - l])
            while i + z[i] < n and nums[z[i]] == nums[i + z[i]]:
                z[i] += 1
            if i + z[i] > r:
                l, r = i, i + z[i]
        count = 0
        below = [0] * (n + 1)  # the row for i + 1
        for i in range(n - 1, 0, -1):
            row = [0] * (n + 1)  # row[j]: common prefix of nums[i:] and nums[j:]
            for j in range(n - 1, i, -1):
                if nums[i] == nums[j]:
                    row[j] = below[j + 1] + 1
            for j in range(i + 1, n):  # nums1 = [0, i), nums2 = [i, j), nums3 = [j, n)
                if (i <= j - i and z[i] >= i) or (j - i <= n - j and row[j] >= j - i):
                    count += 1
            below = row
        return count
