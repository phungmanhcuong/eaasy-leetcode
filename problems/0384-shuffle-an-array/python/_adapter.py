def run(args):
    """args: [nums]. Checks that shuffle returns a permutation, that reset returns the original order, and that
    the shuffle is uniform (all orders for up to 3 elements; every value at every position for more)."""
    original = list(args[0])
    n = len(original)
    ordered = sorted(original)
    sol = Solution(list(original))
    perms = math.factorial(n)
    full = n <= 3  # count whole permutations only when there are few
    per = 10000
    trials = per * (perms if full else n)
    orders = Counter()
    at = [[0] * n for _ in range(n)]  # at[pos][k]: how often the k-th original value landed at position pos
    where = {v: k for k, v in enumerate(original)}
    for t in range(trials):
        s = sol.shuffle()
        if sorted(s) != ordered:
            return f"shuffle returned {s}, which is not a permutation of the input"
        if full:
            orders[tuple(s)] += 1
        else:
            for pos, v in enumerate(s):
                at[pos][where[v]] += 1
        if t % 1000 == 0 and sol.reset() != original:
            return "reset did not return the original order"
    if full:
        if len(orders) != perms:
            return f"only {len(orders)} of {perms} orders were produced"
        for order, c in orders.items():
            if not per * 0.93 <= c <= per * 1.07:
                return f"not uniform: order {list(order)} produced {c} times, expected about {per}"
    else:
        for pos in range(n):
            for k in range(n):
                if not per * 0.93 <= at[pos][k] <= per * 1.07:
                    return f"not uniform: value {original[k]} at position {pos} {at[pos][k]} times, expected about {per}"
    return "ok" if sol.reset() == original else "reset did not return the original order"
