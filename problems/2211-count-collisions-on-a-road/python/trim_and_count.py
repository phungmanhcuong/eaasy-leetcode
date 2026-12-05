class Solution:
    def countCollisions(self, directions: str) -> int:
        middle = directions.lstrip("L").rstrip("R")  # these cars escape and never hit anything
        return sum(c != "S" for c in middle)  # every moving car in between crashes once: 1 point each
