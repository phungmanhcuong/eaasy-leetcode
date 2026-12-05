class Solution:
    def countBalls(self, lowLimit: int, highLimit: int) -> int:
        box = Counter(sum(map(int, str(x))) for x in range(lowLimit, highLimit + 1))  # digit sum -> balls
        return max(box.values())
