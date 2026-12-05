def run(args):
    """args: [number of draws]. Returns "uniform" when every result is in 1..10, each value appears within 7 % of
    its expected count, and rand7 is called at most 3 times per draw on average."""
    n = args[0]
    sol = Solution()
    _state["calls"] = 0
    count = Counter()
    for _ in range(n):
        r = sol.rand10()
        if not isinstance(r, int) or not 1 <= r <= 10:
            return f"rand10 returned {r}"
        count[r] += 1
    expected = n / 10
    for v in range(1, 11):
        if not expected * 0.93 <= count[v] <= expected * 1.07:
            return f"not uniform: {v} drawn {count[v]} times, expected about {int(expected)}"
    per_draw = _state["calls"] / n
    if per_draw > 3.0:
        return f"too many calls of rand7 per draw: {per_draw}"
    return "uniform"
