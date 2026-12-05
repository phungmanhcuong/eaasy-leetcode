def run(args):
    """args: [n, blacklist]. With at most 50 allowed numbers: "uniform" when each is picked about equally often
    (within 7 %). Otherwise "valid" when 20000 picks are all allowed and well spread."""
    n, black = args[0], list(args[1])
    blocked = set(black)
    sol = Solution(n, list(black))
    allowed = n - len(black)
    if allowed > 50:
        seen = set()
        for _ in range(20000):
            x = sol.pick()
            if not isinstance(x, int) or not 0 <= x < n or x in blocked:
                return f"pick returned {x}"
            seen.add(x)
        return "valid" if len(seen) > 15000 else f"only {len(seen)} distinct values in 20000 picks"
    per = 10000
    hits = Counter()
    for _ in range(per * allowed):
        x = sol.pick()
        if not isinstance(x, int) or not 0 <= x < n or x in blocked:
            return f"pick returned {x}"
        hits[x] += 1
    for x in range(n):
        if x not in blocked and not per * 0.93 <= hits[x] <= per * 1.07:
            return f"not uniform: {x} picked {hits[x]} times, expected about {per}"
    return "uniform"
