class Solution:
    def minEatingSpeed(self, piles: List[int], h: int) -> int:
        speed = 1
        while sum((p + speed - 1) // speed for p in piles) > h:
            speed += 1
        return speed
