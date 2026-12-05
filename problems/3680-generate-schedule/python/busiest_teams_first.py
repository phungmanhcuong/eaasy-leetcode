class Solution:
    def generateSchedule(self, n: int) -> List[List[int]]:
        if n < 5:
            return []  # the last two teams would have to play every other day
        played = [[False] * n for _ in range(n)]  # played[a][b]: a hosted b already
        left = [2 * (n - 1)] * n  # matches each team still has to play
        res, last = [], ()
        for _ in range(n * (n - 1)):
            best, best_score = None, -1
            for a in range(n):
                if a in last:
                    continue  # a played yesterday
                for b in range(n):
                    if b == a or b in last or played[a][b]:
                        continue
                    if left[a] + left[b] > best_score:  # busiest teams first
                        best, best_score = (a, b), left[a] + left[b]
            if best is None:
                return []  # stuck (does not happen for n >= 5)
            a, b = best
            played[a][b] = True
            left[a] -= 1
            left[b] -= 1
            res.append([a, b])
            last = (a, b)
        return res
