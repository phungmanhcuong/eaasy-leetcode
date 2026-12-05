class Solution:
    def earliestAndLatest(self, n: int, firstPlayer: int, secondPlayer: int) -> List[int]:
        @cache
        def solve(n: int, a: int, b: int) -> tuple:
            """(earliest, latest) round in which players at positions a < b (from 1) meet."""
            if a + b == n + 1:
                return (1, 1)  # they face each other this round
            matches = [(i, n + 1 - i) for i in range(1, n // 2 + 1)]
            stars = {a, b}
            fixed = {i if i in stars else j for i, j in matches if i in stars or j in stars}  # stars always win
            free = [(i, j) for i, j in matches if i not in stars and j not in stars]
            if n % 2:
                fixed.add((n + 1) // 2)  # the middle player goes through
            best, worst = inf, 0
            for choice in product((0, 1), repeat=len(free)):
                winners = sorted(fixed | {pair[c] for pair, c in zip(free, choice)})  # winners keep their order
                lo, hi = solve((n + 1) // 2, winners.index(a) + 1, winners.index(b) + 1)
                best, worst = min(best, lo + 1), max(worst, hi + 1)
            return (best, worst)

        return list(solve(n, firstPlayer, secondPlayer))
