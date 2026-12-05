class Solution:
    def sumSubarrayMins(self, arr: List[int]) -> int:
        ending = [0] * len(arr)  # sum of the minimums of all subarrays that end at i
        stack = []  # indices with strictly increasing values
        for i, x in enumerate(arr):
            while stack and arr[stack[-1]] >= x:
                stack.pop()
            prev = stack[-1] if stack else -1  # the previous strictly smaller element
            # starts in (prev, i]: the minimum is x; starts <= prev: the same minimums as for end = prev
            ending[i] = x * (i - prev) + (ending[prev] if prev >= 0 else 0)
            stack.append(i)
        return sum(ending) % 1_000_000_007
