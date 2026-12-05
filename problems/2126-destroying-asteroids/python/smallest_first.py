class Solution:
    def asteroidsDestroyed(self, mass: int, asteroids: List[int]) -> bool:
        for x in sorted(asteroids):
            if mass < x:
                return False  # the smallest one left is already too big
            mass += x
        return True
