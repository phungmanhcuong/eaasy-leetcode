class Solution:
    def makeIntegerBeautiful(self, n: int, target: int) -> int:
        x, base = 0, 1
        while sum(map(int, str(n + x))) > target:
            base *= 10
            x = (base - n % base) % base  # round n up to the next multiple of base
        return x
