class Solution:
    def maxHeightOfTriangle(self, red: int, blue: int) -> int:
        def height(a: int, b: int) -> int:
            """Height when the first row uses colour a, the second colour b, and so on."""
            have = [a, b]
            row = 1
            while have[(row - 1) % 2] >= row:
                have[(row - 1) % 2] -= row
                row += 1
            return row - 1

        return max(height(red, blue), height(blue, red))
