class Solution:
    def calculate(self, s: str) -> int:
        pos = 0
        n = len(s)

        def term() -> int:
            """term = number | '(' expression ')'."""
            nonlocal pos
            if s[pos] == "(":
                pos += 1  # '('
                value = expression()
                pos += 1  # ')'
                return value
            value = 0
            while pos < n and s[pos].isdigit():
                value = value * 10 + int(s[pos])
                pos += 1
            return value

        def expression() -> int:
            """expression = [sign] term { ('+' | '-') term } ; stops at ')' or at the end."""
            nonlocal pos
            result, sign = 0, 1
            while pos < n:
                c = s[pos]
                if c == " ":
                    pos += 1
                elif c in "+-":
                    sign = 1 if c == "+" else -1
                    pos += 1
                elif c == ")":
                    break  # the caller consumes the closing parenthesis
                else:
                    result += sign * term()
                    sign = 1
            return result

        return expression()
