class Solution:
    def fallingSquares(self, positions: List[List[int]]) -> List[int]:
        # compress the coordinates that matter: the first and the last unit column of each square
        points = sorted({x for left, side in positions for x in (left, left + side - 1)})
        index = {x: i for i, x in enumerate(points)}
        m = len(points)
        tree = [0] * (4 * m)  # maximum height in the node's range
        lazy = [0] * (4 * m)  # pending assignment for the whole range (0: none)

        def push(node: int) -> None:
            if lazy[node]:
                for child in (2 * node, 2 * node + 1):
                    tree[child] = lazy[child] = lazy[node]
                lazy[node] = 0

        def query(node: int, lo: int, hi: int, l: int, r: int) -> int:
            if r < lo or hi < l:
                return 0
            if l <= lo and hi <= r:
                return tree[node]
            push(node)
            mid = (lo + hi) // 2
            return max(query(2 * node, lo, mid, l, r), query(2 * node + 1, mid + 1, hi, l, r))

        def assign(node: int, lo: int, hi: int, l: int, r: int, value: int) -> None:
            if r < lo or hi < l:
                return
            if l <= lo and hi <= r:
                tree[node] = lazy[node] = value
                return
            push(node)
            mid = (lo + hi) // 2
            assign(2 * node, lo, mid, l, r, value)
            assign(2 * node + 1, mid + 1, hi, l, r, value)
            tree[node] = max(tree[2 * node], tree[2 * node + 1])

        res = []
        best = 0
        for left, side in positions:
            l, r = index[left], index[left + side - 1]
            height = query(1, 0, m - 1, l, r) + side  # lands on the highest point below it
            assign(1, 0, m - 1, l, r, height)
            best = max(best, height)
            res.append(best)
        return res
