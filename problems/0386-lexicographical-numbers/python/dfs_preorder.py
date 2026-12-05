class Solution:
    def lexicalOrder(self, n: int) -> List[int]:
        res = []

        def visit(cur: int) -> None:
            if cur > n:
                return
            res.append(cur)  # a number comes before all numbers that extend it
            for digit in range(10):
                visit(cur * 10 + digit)

        for first in range(1, 10):
            visit(first)
        return res
