class Solution:
    def countConsistent(self, nums: List[int]) -> int:
        n, BITS = len(nums), 20
        left, right = [-1] * n, [n] * n  # the subarray may start after left[i] and end before right[i]
        stack = []
        for i, x in enumerate(nums):  # previous value <= x (so the leftmost minimum owns the subarray)
            while stack and nums[stack[-1]] > x:
                stack.pop()
            left[i] = stack[-1] if stack else -1
            stack.append(i)
        stack = []
        for i in range(n - 1, -1, -1):  # next value < nums[i]
            while stack and nums[stack[-1]] >= nums[i]:
                stack.pop()
            right[i] = stack[-1] if stack else n
            stack.append(i)
        last_missing = [-1] * BITS  # last index so far whose value lacks bit b
        for i, x in enumerate(nums):
            for b in range(BITS):
                if x >> b & 1:
                    left[i] = max(left[i], last_missing[b])  # that element would break the AND
            for b in range(BITS):
                if not x >> b & 1:
                    last_missing[b] = i
        next_missing = [n] * BITS
        total = 0
        for i in range(n - 1, -1, -1):
            x = nums[i]
            for b in range(BITS):
                if x >> b & 1:
                    right[i] = min(right[i], next_missing[b])
            for b in range(BITS):
                if not x >> b & 1:
                    next_missing[b] = i
            total += (i - left[i]) * (right[i] - i)  # starts times ends
        return total
