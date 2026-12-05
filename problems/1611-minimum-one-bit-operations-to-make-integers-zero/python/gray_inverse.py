class Solution:
    def minimumOneBitOperations(self, n: int) -> int:
        steps = 0
        while n:
            steps ^= n  # XOR of n, n >> 1, n >> 2, ... turns a Gray code back into its position
            n >>= 1
        return steps
