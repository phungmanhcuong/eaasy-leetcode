class Solution:
    def valueAfterKSeconds(self, n: int, k: int) -> int:
        a = [1] * n
        for _ in range(k):
            for i in range(1, n):
                a[i] = (a[i] + a[i - 1]) % 1_000_000_007  # every value becomes the sum of everything up to it
        return a[-1]
