class Solution:
    def countEven(self, num: int) -> int:
        return sum(1 for x in range(1, num + 1) if sum(map(int, str(x))) % 2 == 0)
