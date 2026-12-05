class Solution:
    def construct(self, grid: List[List[int]]) -> "Node":
        def build(r: int, c: int, size: int) -> "Node":
            """Quad tree of the square with top-left corner (r, c) and side `size`."""
            if size == 1:
                return Node(grid[r][c] == 1, True)
            half = size // 2
            tl = build(r, c, half)
            tr = build(r, c + half, half)
            bl = build(r + half, c, half)
            br = build(r + half, c + half, half)
            if (tl.isLeaf and tr.isLeaf and bl.isLeaf and br.isLeaf
                    and tl.val == tr.val == bl.val == br.val):
                return Node(tl.val, True)  # four equal leaves: the whole square is uniform
            return Node(True, False, tl, tr, bl, br)

        return build(0, 0, len(grid))
