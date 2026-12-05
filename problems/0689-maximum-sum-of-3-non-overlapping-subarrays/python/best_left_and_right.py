class Solution:
    def maxSumOfThreeSubarrays(self, nums: List[int], k: int) -> List[int]:
        prefix = list(accumulate(nums, initial=0))
        window = [prefix[i + k] - prefix[i] for i in range(len(nums) - k + 1)]  # sum of nums[i : i + k]
        count = len(window)
        left = [0] * count  # left[i]: start of the best window among 0..i (the earliest on ties)
        for i in range(1, count):
            left[i] = i if window[i] > window[left[i - 1]] else left[i - 1]
        right = [count - 1] * count  # right[i]: start of the best window among i.. (the earliest on ties)
        for i in range(count - 2, -1, -1):
            right[i] = i if window[i] >= window[right[i + 1]] else right[i + 1]
        best, res = -1, []
        for mid in range(k, count - k):  # the middle window starts at mid
            l, r = left[mid - k], right[mid + k]
            total = window[l] + window[mid] + window[r]
            if total > best:  # strict: the first maximum has the smallest indices
                best, res = total, [l, mid, r]
        return res
