class Solution:
    def twoEggDrop(self, n: int) -> int:
        k = 0
        while k * (k + 1) // 2 < n:  # k drops can cover k + (k - 1) + ... + 1 floors
            k += 1
        return k
