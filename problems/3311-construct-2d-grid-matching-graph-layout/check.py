def check(args, expected, actual):
    """Any grid works if it uses every node once and its neighbouring cells are exactly the edges."""
    n, edges = args
    if not isinstance(actual, list) or not actual or not all(isinstance(r, list) for r in actual):
        return False
    width = len(actual[0])
    if any(len(r) != width for r in actual):
        return False
    cells = [v for r in actual for v in r]
    if sorted(cells) != list(range(n)):
        return False
    want = {frozenset(e) for e in edges}
    got = set()
    for i, row in enumerate(actual):
        for j, v in enumerate(row):
            if j + 1 < width:
                got.add(frozenset((v, row[j + 1])))
            if i + 1 < len(actual):
                got.add(frozenset((v, actual[i + 1][j])))
    return got == want
