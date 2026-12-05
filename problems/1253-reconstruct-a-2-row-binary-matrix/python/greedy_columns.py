class Solution:
    def reconstructMatrix(self, upper: int, lower: int, colsum: List[int]) -> List[List[int]]:
        n = len(colsum)
        top, bottom = [0] * n, [0] * n
        for i, s in enumerate(colsum):
            if s == 2:  # forced: a 1 in both rows
                top[i] = bottom[i] = 1
                upper -= 1
                lower -= 1
        for i, s in enumerate(colsum):
            if s == 1:
                if upper >= lower:  # give it to the row that still needs more
                    top[i] = 1
                    upper -= 1
                else:
                    bottom[i] = 1
                    lower -= 1
        return [top, bottom] if upper == 0 and lower == 0 else []
