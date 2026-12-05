class Solution:
    def findKthNumber(self, n: int, k: int) -> int:
        cur = 1
        for _ in range(k - 1):  # problem 386: the successor in dictionary order
            if cur * 10 <= n:
                cur *= 10
            else:
                while cur % 10 == 9 or cur == n:
                    cur //= 10
                cur += 1
        return cur
