class Solution:
    def evalRPN(self, tokens: List[str]) -> int:
        pos = len(tokens) - 1  # index of the next token to read, moving right to left

        def evaluate() -> int:
            """Evaluates the sub-expression that ENDS at tokens[pos] and moves pos in front of it."""
            nonlocal pos
            t = tokens[pos]
            pos -= 1
            if t not in ("+", "-", "*", "/"):
                return int(t)
            right = evaluate()  # read backwards, the right operand comes first
            left = evaluate()
            if t == "+":
                return left + right
            if t == "-":
                return left - right
            if t == "*":
                return left * right
            quotient = abs(left) // abs(right)  # truncate towards zero
            return quotient if (left < 0) == (right < 0) else -quotient

        return evaluate()
