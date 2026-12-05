class Solution:
    def sumZero(self, n: int) -> List[int]:
        res = [0] if n % 2 else []  # an odd count needs a 0 in the middle
        for k in range(1, n // 2 + 1):
            res += [k, -k]  # a pair that cancels
        return res
