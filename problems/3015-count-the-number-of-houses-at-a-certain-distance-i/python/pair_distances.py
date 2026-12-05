class Solution:
    def countOfPairs(self, n: int, x: int, y: int) -> List[int]:
        res = [0] * n
        for i in range(1, n + 1):
            for j in range(i + 1, n + 1):
                via = min(abs(i - x) + 1 + abs(j - y), abs(i - y) + 1 + abs(j - x))  # using the extra road
                res[min(j - i, via) - 1] += 2  # (i, j) and (j, i)
        return res
