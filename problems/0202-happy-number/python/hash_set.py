class Solution:
    def isHappy(self, n: int) -> bool:
        seen = set()
        while n != 1 and n not in seen:  # stop at 1, or when a number comes back
            seen.add(n)
            n = sum(int(d) ** 2 for d in str(n))
        return n == 1
