class Solution:
    def evaluate(self, expression: str) -> int:
        tokens = expression.replace("(", " ( ").replace(")", " ) ").split()
        scopes = []  # a dict per open let; the innermost last
        pos = 0

        def lookup(name: str) -> int:
            for scope in reversed(scopes):  # from the innermost scope outwards
                if name in scope:
                    return scope[name]
            raise KeyError(name)

        def parse() -> int:
            """Evaluates the expression that starts at tokens[pos] and moves pos past it."""
            nonlocal pos
            tok = tokens[pos]
            if tok != "(":
                pos += 1
                return int(tok) if tok[0] == "-" or tok[0].isdigit() else lookup(tok)
            pos += 1  # "("
            op = tokens[pos]
            pos += 1
            if op == "add" or op == "mult":
                a = parse()
                b = parse()
                value = a + b if op == "add" else a * b
            else:  # let
                scopes.append({})
                while True:
                    # the body is the last item: it starts with "(" or is directly followed by ")"
                    if tokens[pos] == "(" or tokens[pos + 1] == ")":
                        value = parse()
                        break
                    name = tokens[pos]
                    pos += 1
                    scopes[-1][name] = parse()  # evaluated with the bindings made so far
                scopes.pop()
            pos += 1  # ")"
            return value

        return parse()
