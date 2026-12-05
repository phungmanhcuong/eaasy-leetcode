class Solution:
    def sumSubarrayMins(self, arr: List[int]) -> int:
        n = len(arr)
        left = [-1] * n  # index of the previous strictly smaller element
        right = [n] * n  # index of the next smaller-or-equal element
        stack = []
        for i, x in enumerate(arr):
            while stack and arr[stack[-1]] >= x:
                right[stack.pop()] = i  # x is the first element to the right that is not larger
            if stack:
                left[i] = stack[-1]
            stack.append(i)
        # subarrays with arr[i] as their (leftmost) minimum: start in (left, i], end in [i, right)
        return sum(x * (i - left[i]) * (right[i] - i) for i, x in enumerate(arr)) % 1_000_000_007
