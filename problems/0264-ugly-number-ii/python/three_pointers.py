class Solution:
    def nthUglyNumber(self, n: int) -> int:
        ugly = [1] * n
        i2 = i3 = i5 = 0  # ugly[i2] * 2 is the next candidate from the "times 2" stream, and so on
        for k in range(1, n):
            nxt = min(ugly[i2] * 2, ugly[i3] * 3, ugly[i5] * 5)
            ugly[k] = nxt
            # advance EVERY stream that produced this value, so that duplicates such as 6 = 2*3 = 3*2 are skipped
            if nxt == ugly[i2] * 2:
                i2 += 1
            if nxt == ugly[i3] * 3:
                i3 += 1
            if nxt == ugly[i5] * 5:
                i5 += 1
        return ugly[n - 1]
