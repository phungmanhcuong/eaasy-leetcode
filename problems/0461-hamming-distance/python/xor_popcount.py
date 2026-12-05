class Solution:
    def hammingDistance(self, x: int, y: int) -> int:
        diff = x ^ y  # a 1 exactly where the two numbers differ
        count = 0
        while diff:
            diff &= diff - 1  # clear the lowest set bit
            count += 1
        return count
