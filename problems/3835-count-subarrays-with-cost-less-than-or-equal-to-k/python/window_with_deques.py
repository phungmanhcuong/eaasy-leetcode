class Solution:
    def countSubarrays(self, nums: List[int], k: int) -> int:
        max_q, min_q = deque(), deque()  # indices; values decreasing / increasing
        count = left = 0
        for right, x in enumerate(nums):
            while max_q and nums[max_q[-1]] <= x:
                max_q.pop()
            max_q.append(right)
            while min_q and nums[min_q[-1]] >= x:
                min_q.pop()
            min_q.append(right)
            while (nums[max_q[0]] - nums[min_q[0]]) * (right - left + 1) > k:
                left += 1  # too costly: shrink from the left
                if max_q[0] < left:
                    max_q.popleft()
                if min_q[0] < left:
                    min_q.popleft()
            count += right - left + 1  # every left end from left to right works
        return count
