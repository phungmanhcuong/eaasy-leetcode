class Solution:
    def basicCalculatorIV(self, expression: str, evalvars: List[str], evalints: List[int]) -> List[str]:
        values = dict(zip(evalvars, evalints))
        tokens = re.findall(r"\d+|[a-z]+|[()+*-]", expression)
        pos = 0

        # a polynomial is a dict: sorted tuple of variable names -> coefficient; () is the constant term

        def multiply(p: dict, q: dict) -> dict:
            res = defaultdict(int)
            for vars1, c1 in p.items():
                for vars2, c2 in q.items():
                    res[tuple(sorted(vars1 + vars2))] += c1 * c2  # canonical form: a*b and b*a are one term
            return res

        def atom() -> dict:
            """atom := number | variable | "(" expr ")" """
            nonlocal pos
            tok = tokens[pos]
            pos += 1
            if tok == "(":
                p = expr()
                pos += 1  # ")"
                return p
            if tok.isdigit():
                return {(): int(tok)}
            if tok in values:
                return {(): values[tok]}
            return {(tok,): 1}

        def term() -> dict:
            """term := atom ("*" atom)*"""
            nonlocal pos
            p = atom()
            while pos < len(tokens) and tokens[pos] == "*":
                pos += 1
                p = multiply(p, atom())
            return p

        def expr() -> dict:
            """expr := term (("+" | "-") term)*"""
            nonlocal pos
            p = defaultdict(int, term())
            while pos < len(tokens) and tokens[pos] in ("+", "-"):
                sign = 1 if tokens[pos] == "+" else -1
                pos += 1
                for variables, c in term().items():
                    p[variables] += sign * c
            return p

        poly = expr()
        # higher degree first, then alphabetical by the variables; zero terms are dropped
        terms = sorted((v for v, c in poly.items() if c), key=lambda v: (-len(v), v))
        return ["*".join((str(poly[v]),) + v) for v in terms]
