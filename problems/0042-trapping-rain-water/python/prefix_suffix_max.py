class Solution:
    def trap(self, height: List[int]) -> int:
        n = len(height)
        right_max = [0] * (n + 1)  # right_max[i]: highest wall in height[i:]
        for i in range(n - 1, -1, -1):
            right_max[i] = max(right_max[i + 1], height[i])
        water = 0
        left_max = 0  # highest wall in height[:i + 1]
        for i in range(n):
            left_max = max(left_max, height[i])
            water += min(left_max, right_max[i]) - height[i]
        return water
