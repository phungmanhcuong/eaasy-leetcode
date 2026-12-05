class Solution:
    def constructRectangle(self, area: int) -> List[int]:
        width = isqrt(area)  # the largest possible width: W <= L means W * W <= area
        while area % width:
            width -= 1  # the first divisor below the square root gives the closest pair
        return [area // width, width]
