class Solution:
    def getSum(self, nums: List[int]) -> int:
        n = len(nums)
        pre = [0]
        for x in nums:
            pre.append(pre[-1] + x)
        t = [0] * (2 * n + 1)  # separators (0) between and around the numbers
        t[1::2] = nums
        m = len(t)
        rad = [0] * m  # t[i - rad .. i + rad] is a palindrome
        center = right = best = 0
        for i in range(m):
            r = min(right - i, rad[2 * center - i]) if i < right else 0  # reuse the mirror's answer
            while i - r - 1 >= 0 and i + r + 1 < m and t[i - r - 1] == t[i + r + 1]:
                r += 1
            rad[i] = r
            if i + r > right:
                center, right = i, i + r
            if r:
                start = (i - r) // 2  # back to positions in nums: length r
                best = max(best, pre[start + r] - pre[start])
        return best
