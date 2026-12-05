class Solution:
    def findIntegers(self, n: int) -> int:
        count = 1  # the number 0
        stack = [1]  # valid numbers still to be extended
        while stack:
            x = stack.pop()
            if x > n:
                continue
            count += 1
            stack.append(x << 1)  # append a 0: always allowed
            if x & 1 == 0:
                stack.append(x << 1 | 1)  # append a 1: only after a 0
        return count
