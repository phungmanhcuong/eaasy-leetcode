class Solution:
    def minAllOneMultiple(self, k: int) -> int:
        if k % 2 == 0 or k % 5 == 0:
            return -1  # a number made of 1s ends in 1: never even, never a multiple of 5
        r = 0
        for length in range(1, k + 1):
            r = (r * 10 + 1) % k  # the remainder of 11...1 with this many ones
            if r == 0:
                return length
        return -1
