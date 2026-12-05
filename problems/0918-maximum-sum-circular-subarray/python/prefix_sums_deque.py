class Solution:
    def maxSubarraySumCircular(self, nums: List[int]) -> int:
        n = len(nums)
        prefix = list(accumulate(nums + nums, initial=0))  # prefix sums of nums written twice
        best = -inf
        window = deque([0])  # candidate starts, their prefix sums increasing
        for j in range(1, 2 * n + 1):
            if window[0] < j - n:
                window.popleft()  # a subarray may have at most n elements
            best = max(best, prefix[j] - prefix[window[0]])  # the smallest prefix in the window
            while window and prefix[window[-1]] >= prefix[j]:
                window.pop()
            window.append(j)
        return best
