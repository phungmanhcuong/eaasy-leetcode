class Solution:
    def minOperations(self, k: int) -> int:
        # raise the 1 up to v (v - 1 steps), then copy it until the total reaches k
        return min((v - 1) + (-(-k // v) - 1) for v in range(1, k + 1))
