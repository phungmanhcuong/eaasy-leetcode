class Solution:
    def replaceNonCoprimes(self, nums: List[int]) -> List[int]:
        stack = []
        for x in nums:
            while stack and gcd(stack[-1], x) > 1:  # they share a factor: merge
                top = stack.pop()
                x = top // gcd(top, x) * x  # the LCM
            stack.append(x)
        return stack
