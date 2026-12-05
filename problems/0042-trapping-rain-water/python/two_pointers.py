class Solution:
    def trap(self, height: List[int]) -> int:
        lo, hi = 0, len(height) - 1
        left_max = right_max = 0  # highest wall seen from each side
        water = 0
        while lo < hi:
            if height[lo] < height[hi]:
                # a wall at least as high as height[hi] stands to the right: left_max decides the level here
                left_max = max(left_max, height[lo])
                water += left_max - height[lo]
                lo += 1
            else:
                right_max = max(right_max, height[hi])
                water += right_max - height[hi]
                hi -= 1
        return water
