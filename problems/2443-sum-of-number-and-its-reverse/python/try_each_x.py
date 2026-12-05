class Solution:
    def sumOfNumberAndReverse(self, num: int) -> bool:
        return any(x + int(str(x)[::-1]) == num for x in range(num + 1))
