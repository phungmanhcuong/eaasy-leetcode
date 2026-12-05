class Solution:
    def maxValidSplits(self, nums: List[int]) -> int:
        def score(arr: List[int]) -> int:
            m = len(arr)
            suf = [0] * (m + 1)  # gcd of arr[i:]
            for i in range(m - 1, -1, -1):
                suf[i] = gcd(suf[i + 1], arr[i])
            pre, count = 0, 0
            for i in range(m - 1):
                pre = gcd(pre, arr[i])
                count += pre == suf[i + 1]
            return count

        best = score(nums)  # remove nothing
        for skip in range(len(nums)):
            best = max(best, score(nums[:skip] + nums[skip + 1:]))
        return best
