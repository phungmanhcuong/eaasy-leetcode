class Solution:
    def find132pattern(self, nums: List[int]) -> bool:
        stack = []  # candidates for the '3', smallest on top
        two = -inf  # best '2' so far: the largest value that has a larger value to its left
        for x in reversed(nums):
            if x < two:
                return True  # x is a '1': smaller than a '2' that has a '3' between them
            while stack and stack[-1] < x:
                two = stack.pop()  # x is a '3' for everything smaller to its right
            stack.append(x)
        return False
