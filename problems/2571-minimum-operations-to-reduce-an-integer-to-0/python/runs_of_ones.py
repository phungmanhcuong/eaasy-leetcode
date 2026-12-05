class Solution:
    def minOperations(self, n: int) -> int:
        ops = 0
        while n:
            if n & 3 == 3:  # two or more 1s at the bottom: add 1 to make them carry
                n += 1
                ops += 1
            elif n & 1:  # a lone 1: subtract it
                n -= 1
                ops += 1
            else:
                n >>= 1  # zeros cost nothing
        return ops
