class Solution:
    def checkGoodInteger(self, n: int) -> bool:
        return sum(int(c) ** 2 - int(c) for c in str(n)) >= 50  # square sum minus digit sum
