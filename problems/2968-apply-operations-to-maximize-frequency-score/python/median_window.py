class Solution:
    def maxFrequencyScore(self, nums: List[int], k: int) -> int:
        a = sorted(nums)
        pre = [0]
        for x in a:
            pre.append(pre[-1] + x)

        def cost(l: int, r: int) -> int:
            """Cost to move a[l..r] to their median."""
            m = (l + r) // 2
            below = a[m] * (m - l) - (pre[m] - pre[l])  # raise the smaller ones
            above = (pre[r + 1] - pre[m + 1]) - a[m] * (r - m)  # lower the bigger ones
            return below + above

        best = left = 0
        for right in range(len(a)):
            while cost(left, right) > k:
                left += 1  # too expensive: drop the smallest number
            best = max(best, right - left + 1)
        return best
