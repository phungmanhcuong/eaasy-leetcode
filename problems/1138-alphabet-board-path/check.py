def check(args, expected, actual):
    """Any shortest move sequence that stays on the board and types the target."""
    target = args[0]
    if not isinstance(actual, str) or len(actual) != len(expected):
        return False
    board = ["abcde", "fghij", "klmno", "pqrst", "uvwxy", "z"]
    r = c = 0
    typed = []
    for move in actual:
        if move == "!":
            typed.append(board[r][c])
            continue
        if move not in "UDLR":
            return False
        r += (move == "D") - (move == "U")
        c += (move == "R") - (move == "L")
        if not (0 <= r < 6 and 0 <= c < len(board[r])):
            return False  # stepped off the board (row 5 has only one cell)
    return "".join(typed) == target
