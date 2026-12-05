class Solution:
    def parseBoolExpr(self, expression: str) -> bool:
        stack = []
        for c in expression:
            if c == ",":
                continue
            if c != ")":
                stack.append(c)  # operators, '(' and the values t / f
                continue
            operands = set()
            while stack[-1] != "(":  # the operands of the innermost open operator
                operands.add(stack.pop())
            stack.pop()  # '('
            op = stack.pop()
            if op == "&":
                value = "f" not in operands
            elif op == "|":
                value = "t" in operands
            else:
                value = "f" in operands  # '!': its single operand was false
            stack.append("t" if value else "f")
        return stack[-1] == "t"
