class Solution:
    def generateKey(self, num1: int, num2: int, num3: int) -> int:
        a, b, c = (str(x).zfill(4) for x in (num1, num2, num3))
        return int("".join(min(t) for t in zip(a, b, c)))  # the smallest digit at each position
