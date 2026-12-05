class Solution:
    def combinationSum3(self, k: int, n: int) -> List[List[int]]:
        res = []
        cur = []

        def build(left: int, remaining: int, start: int) -> None:
            if left == 0:
                if remaining == 0:
                    res.append(cur[:])
                return
            # d must leave left - 1 larger digits (d <= 10 - left) and must not exceed what remains
            for d in range(start, min(10 - left, remaining) + 1):
                cur.append(d)
                build(left - 1, remaining - d, d + 1)
                cur.pop()

        build(k, n, 1)
        return res
