class Solution:
    def numSquares(self, n: int) -> int:
        squares = [k * k for k in range(1, isqrt(n) + 1)]
        seen = {n}
        level = [n]
        steps = 0
        while level:
            steps += 1
            nxt = []
            for rest in level:
                for sq in squares:
                    if sq > rest:
                        break
                    if sq == rest:
                        return steps  # the first level that reaches 0 uses the fewest squares
                    if rest - sq not in seen:
                        seen.add(rest - sq)
                        nxt.append(rest - sq)
            level = nxt
        return steps
