def check(args, expected, actual):
    """Any valid placement of the two brackets with the smallest value."""
    expr = args[0]

    def value(s):
        if not isinstance(s, str) or s.count("(") != 1 or s.count(")") != 1:
            return None
        if s.replace("(", "").replace(")", "") != expr:
            return None
        i, p, j = s.index("("), s.index("+"), s.index(")")
        if not i < p < j or s[i + 1] == "+" or s[j - 1] == "+":
            return None
        a, d = s[:i], s[j + 1:]
        b, c = s[i + 1:j].split("+")
        return (int(a) if a else 1) * (int(b) + int(c)) * (int(d) if d else 1)

    v = value(actual)
    return v is not None and v == value(expected)
