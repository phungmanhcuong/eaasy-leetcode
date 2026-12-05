def run(args):
    """args: [m, n]. Checks that flipping m * n times yields every cell exactly once, that reset allows the same
    again, and (for at most 6 cells) that the first and second flips after a reset are uniform. Returns "ok"."""
    m, n = args
    sol = Solution(m, n)
    for _ in range(2):
        seen = set()
        for _ in range(m * n):
            cell = sol.flip()
            if len(cell) != 2 or not (0 <= cell[0] < m and 0 <= cell[1] < n):
                return "flip returned a cell outside the matrix"
            if tuple(cell) in seen:
                return f"the cell {list(cell)} was returned twice before a reset"
            seen.add(tuple(cell))
        sol.reset()
    if m * n <= 6:
        per = 10000
        first, second = Counter(), Counter()
        for _ in range(per * m * n):
            first[tuple(sol.flip())] += 1
            if m * n > 1:
                second[tuple(sol.flip())] += 1
            sol.reset()
        for r in range(m):
            for c in range(n):
                if not per * 0.93 <= first[(r, c)] <= per * 1.07:
                    return f"not uniform: a cell was the first flip {first[(r, c)]} times, expected about {per}"
                if m * n > 1 and not per * 0.93 <= second[(r, c)] <= per * 1.07:
                    return f"not uniform: a cell was the second flip {second[(r, c)]} times, expected about {per}"
    return "ok"
