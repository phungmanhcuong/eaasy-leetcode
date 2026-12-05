class Solution:
    def combine(self, n: int, k: int) -> List[List[int]]:
        res = []
        cur = []

        def build(start: int) -> None:
            if len(cur) == k:
                res.append(cur[:])
                return
            need = k - len(cur)
            # the value chosen here must leave at least need - 1 larger values: v <= n - need + 1
            for v in range(start, n - need + 2):
                cur.append(v)
                build(v + 1)  # only larger values may follow
                cur.pop()

        build(1)
        return res
