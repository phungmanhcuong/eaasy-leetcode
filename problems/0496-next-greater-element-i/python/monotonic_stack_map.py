class Solution:
    def nextGreaterElement(self, nums1: List[int], nums2: List[int]) -> List[int]:
        nxt = {}  # value -> the first greater value to its right in nums2
        stack = []  # values still waiting for a greater one; decreasing
        for x in nums2:
            while stack and stack[-1] < x:
                nxt[stack.pop()] = x  # x is the next greater element of everything smaller on the stack
            stack.append(x)
        return [nxt.get(x, -1) for x in nums1]  # still on the stack at the end: nothing greater
