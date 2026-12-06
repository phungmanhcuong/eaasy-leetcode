from collections import deque


def next_greater(nums) -> list:
    """For each index, the index of the next strictly bigger value, or -1."""
    res = [-1] * len(nums)
    stack = []  # indexes still waiting for a bigger value; their values go down from bottom to top
    for i, x in enumerate(nums):
        while stack and nums[stack[-1]] < x:
            res[stack.pop()] = i  # x is the first bigger value for that index
        stack.append(i)
    return res


def window_maxima(nums, k: int) -> list:
    """Maximum of every window of size k, using a deque of indexes with falling values."""
    dq, res = deque(), []
    for i, x in enumerate(nums):
        while dq and nums[dq[-1]] <= x:
            dq.pop()  # smaller values can never be a maximum again
        dq.append(i)
        if dq[0] <= i - k:
            dq.popleft()  # left the window
        if i >= k - 1:
            res.append(nums[dq[0]])
    return res
