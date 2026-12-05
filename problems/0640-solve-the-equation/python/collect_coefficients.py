class Solution:
    def solveEquation(self, equation: str) -> str:
        def collect(side: str) -> Tuple[int, int]:
            """Returns (coefficient of x, constant) of one side."""
            coef = constant = 0
            # every term with its sign: an optional sign, optional digits, an optional x
            for sign, digits, x in re.findall(r"([+-]?)(\d*)(x?)", side):
                if not digits and not x:
                    continue  # the empty match at the end
                value = int(digits) if digits else 1  # a bare "x" means 1x; "0x" keeps its 0
                if sign == "-":
                    value = -value
                if x:
                    coef += value
                else:
                    constant += value
            return coef, constant

        left, right = equation.split("=")
        a1, c1 = collect(left)
        a2, c2 = collect(right)
        a, b = a1 - a2, c2 - c1  # a * x = b
        if a == 0:
            return "Infinite solutions" if b == 0 else "No solution"
        return f"x={b // a}"  # the statement guarantees an integer solution
