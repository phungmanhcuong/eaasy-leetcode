class Solution:
    def mctFromLeafValues(self, arr: List[int]) -> int:
        stack = [inf]  # remaining leaves to the left, strictly decreasing; inf is a wall on the left
        cost = 0
        for x in arr:
            while stack[-1] <= x:
                small = stack.pop()  # a local minimum: pair it with its smaller neighbour and drop it
                cost += small * min(stack[-1], x)
            stack.append(x)
        while len(stack) > 2:
            cost += stack.pop() * stack[-1]  # what is left is decreasing: combine from the right
        return cost
