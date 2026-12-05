class Solution:
    def longestSubarray(self, nums: List[int], limit: int) -> int:
        max_q, min_q = deque(), deque()  # window values: decreasing (front = max), increasing (front = min)
        left = best = 0
        for right, x in enumerate(nums):
            while max_q and max_q[-1] < x:
                max_q.pop()
            max_q.append(x)
            while min_q and min_q[-1] > x:
                min_q.pop()
            min_q.append(x)
            while max_q[0] - min_q[0] > limit:  # too spread out: drop the leftmost value
                if max_q[0] == nums[left]:
                    max_q.popleft()
                if min_q[0] == nums[left]:
                    min_q.popleft()
                left += 1
            best = max(best, right - left + 1)
        return best
