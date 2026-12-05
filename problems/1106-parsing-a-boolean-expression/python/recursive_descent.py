class Solution:
    def parseBoolExpr(self, expression: str) -> bool:
        s = expression
        pos = 0

        def parse() -> bool:
            """expr := 't' | 'f' | op '(' expr (',' expr)* ')'"""
            nonlocal pos
            c = s[pos]
            pos += 1
            if c == "t":
                return True
            if c == "f":
                return False
            pos += 1  # '('
            operands = [parse()]
            while s[pos] == ",":
                pos += 1
                operands.append(parse())  # always parse: the position must advance past every operand
            pos += 1  # ')'
            if c == "&":
                return all(operands)
            if c == "|":
                return any(operands)
            return not operands[0]

        return parse()
