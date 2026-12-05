class Solution:
    def mostCompetitive(self, nums: List[int], k: int) -> List[int]:
        n = len(nums)
        stack = []
        for i, x in enumerate(nums):
            # a smaller number replaces bigger ones in front, if enough numbers remain to fill k places
            while stack and stack[-1] > x and len(stack) - 1 + (n - i) >= k:
                stack.pop()
            if len(stack) < k:
                stack.append(x)
        return stack
