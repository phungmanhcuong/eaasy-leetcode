class Solution:
    def leastOpsExpressTarget(self, x: int, target: int) -> int:
        @cache
        def solve(power: int, value: int) -> int:
            """Cheapest way (one sign per term) to write value * x^power using powers x^power and higher."""
            if value == 0:
                return 0
            unit = power if power else 2  # operators of one term +-x^power, its sign included
            if value == 1:
                return unit
            if power > 40:
                return inf
            quotient, digit = divmod(value, x)
            down = digit * unit + solve(power + 1, quotient)  # add `digit` copies of x^power
            up = (x - digit) * unit + solve(power + 1, quotient + 1)  # overshoot and subtract the difference
            return min(down, up)

        return solve(0, target) - 1  # the first term needs no leading operator
