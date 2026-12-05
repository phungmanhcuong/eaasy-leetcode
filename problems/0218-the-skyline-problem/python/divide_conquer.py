class Solution:
    def getSkyline(self, buildings: List[List[int]]) -> List[List[int]]:
        def merge(a: List[List[int]], b: List[List[int]]) -> List[List[int]]:
            """Merges two skylines: at every x the height is the larger of the two current heights."""
            res = []
            i = j = 0
            ha = hb = 0  # current heights of the two skylines
            while i < len(a) or j < len(b):
                if j == len(b) or (i < len(a) and a[i][0] < b[j][0]):
                    x, ha = a[i]
                    i += 1
                elif i == len(a) or b[j][0] < a[i][0]:
                    x, hb = b[j]
                    j += 1
                else:  # both change at the same x
                    x, ha = a[i]
                    hb = b[j][1]
                    i += 1
                    j += 1
                height = max(ha, hb)
                if not res or res[-1][1] != height:
                    res.append([x, height])
            return res

        def build(lo: int, hi: int) -> List[List[int]]:
            if lo > hi:
                return []
            if lo == hi:  # one building: up at its left edge, down at its right edge
                left, right, height = buildings[lo]
                return [[left, height], [right, 0]]
            mid = (lo + hi) // 2
            return merge(build(lo, mid), build(mid + 1, hi))

        return build(0, len(buildings) - 1)
