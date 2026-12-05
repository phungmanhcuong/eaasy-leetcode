class Solution:
    def constrainedSubsetSum(self, nums: List[int], k: int) -> int:
        best = [0] * len(nums)  # best[i]: best sum of a valid subsequence ending at i
        window = deque()  # indexes in the window, best values decreasing
        for i, x in enumerate(nums):
            if window and window[0] < i - k:
                window.popleft()  # too far back to jump from
            best[i] = x + max(0, best[window[0]] if window else 0)  # start fresh if the best is negative
            while window and best[window[-1]] <= best[i]:
                window.pop()  # never the best again: i is newer and at least as good
            window.append(i)
        return max(best)
