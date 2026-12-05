class Solution:
    def maxResult(self, nums: List[int], k: int) -> int:
        best = [0] * len(nums)  # best[i]: highest score when standing on index i
        best[0] = nums[0]
        window = deque([0])  # indexes in the window, best values decreasing
        for i in range(1, len(nums)):
            if window[0] < i - k:
                window.popleft()  # too far back to jump from
            best[i] = nums[i] + best[window[0]]  # jump from the best reachable index
            while window and best[window[-1]] <= best[i]:
                window.pop()  # never the best again: i is newer and at least as good
            window.append(i)
        return best[-1]
