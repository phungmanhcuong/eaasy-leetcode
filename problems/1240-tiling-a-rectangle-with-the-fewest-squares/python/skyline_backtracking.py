class Solution:
    def tilingRectangle(self, n: int, m: int) -> int:
        best = n * m  # unit squares always work
        heights = [0] * m  # heights[c]: how far column c is already filled (a skyline)

        def search(count: int) -> None:
            nonlocal best
            if count >= best:
                return  # cannot improve
            low = min(range(m), key=heights.__getitem__)  # the leftmost column of minimum height
            if heights[low] == n:
                best = count  # everything is filled
                return
            width = 0  # the flat run of equal height starting at `low`
            while low + width < m and heights[low + width] == heights[low]:
                width += 1
            for size in range(min(width, n - heights[low]), 0, -1):  # large squares first
                for c in range(low, low + size):
                    heights[c] += size
                search(count + 1)
                for c in range(low, low + size):
                    heights[c] -= size

        search(0)
        return best
