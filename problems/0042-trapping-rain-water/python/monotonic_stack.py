class Solution:
    def trap(self, height: List[int]) -> int:
        stack = []  # indices of walls with falling heights
        water = 0
        for i, h in enumerate(height):
            while stack and height[stack[-1]] < h:
                bottom = height[stack.pop()]  # the floor of a basin closed by wall i
                if not stack:
                    break  # no wall on the left: nothing is held
                left = stack[-1]
                level = min(height[left], h) - bottom
                water += level * (i - left - 1)  # one horizontal layer of water
            stack.append(i)
        return water
