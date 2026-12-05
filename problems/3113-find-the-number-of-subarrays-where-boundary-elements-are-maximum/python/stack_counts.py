class Solution:
    def numberOfSubarrays(self, nums: List[int]) -> int:
        stack = []  # [value, copies seen since a bigger value]
        total = 0
        for x in nums:
            while stack and stack[-1][0] < x:
                stack.pop()  # a smaller value can never be the max again
            if stack and stack[-1][0] == x:
                stack[-1][1] += 1
            else:
                stack.append([x, 1])
            total += stack[-1][1]  # pair x with each copy (itself included)
        return total
