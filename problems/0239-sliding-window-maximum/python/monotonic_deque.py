class Solution:
    def maxSlidingWindow(self, nums: List[int], k: int) -> List[int]:
        res = []
        window = deque()  # indices of the window; their values fall from front to back
        for i, x in enumerate(nums):
            if window and window[0] <= i - k:
                window.popleft()  # the front index has left the window
            while window and nums[window[-1]] <= x:
                window.pop()  # smaller and older than x: can never be a maximum again
            window.append(i)
            if i >= k - 1:
                res.append(nums[window[0]])  # the front holds the maximum of the window
        return res
