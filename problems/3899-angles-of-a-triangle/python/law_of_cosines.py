class Solution:
    def internalAngles(self, sides: List[int]) -> List[float]:
        a, b, c = sides
        if a + b <= c or a + c <= b or b + c <= a:
            return []  # flat or impossible

        def angle(x: int, y: int, opposite: int) -> float:
            return math.degrees(math.acos((x * x + y * y - opposite * opposite) / (2 * x * y)))

        return sorted([angle(b, c, a), angle(a, c, b), angle(a, b, c)])
