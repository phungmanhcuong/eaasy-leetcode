class Solution:
    def medianSlidingWindow(self, nums: List[int], k: int) -> List[float]:
        window = []  # the current window, sorted
        res = []
        for i, x in enumerate(nums):
            if i >= k:
                window.pop(bisect_left(window, nums[i - k]))  # the leaving value is certainly there
            insort(window, x)
            if i >= k - 1:
                res.append(float(window[k // 2]) if k % 2 else (window[k // 2 - 1] + window[k // 2]) / 2)
        return res
