def check(args, expected, actual):
    m, n, k = args
    if expected == []:
        return actual == []
    if not isinstance(actual, list) or len(actual) != m:
        return False
    if any(not isinstance(row, str) or len(row) != n or set(row) - {".", "#"} for row in actual):
        return False
    ways = [[0] * n for _ in range(m)]
    for i in range(m):
        for j in range(n):
            if actual[i][j] == "#":
                continue
            if i == 0 and j == 0:
                ways[i][j] = 1
            else:
                ways[i][j] = (ways[i - 1][j] if i else 0) + (ways[i][j - 1] if j else 0)
    return ways[m - 1][n - 1] == k
