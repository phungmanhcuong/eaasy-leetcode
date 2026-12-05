class Solution:
    def cycleLengthQueries(self, n: int, queries: List[List[int]]) -> List[int]:
        res = []
        for a, b in queries:
            steps = 0
            while a != b:
                if a > b:
                    a //= 2  # the bigger number is the deeper node (or the same depth): move it up
                else:
                    b //= 2
                steps += 1
            res.append(steps + 1)  # the path between them plus the new edge
        return res
