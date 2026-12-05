class Solution:
    def fractionAddition(self, expression: str) -> str:
        num, den = 0, 1  # the running sum is num / den
        # every fraction with its sign: an optional sign, digits, '/', digits
        for sign, a, b in re.findall(r"([+-]?)(\d+)/(\d+)", expression):
            a, b = int(a), int(b)
            if sign == "-":
                a = -a
            # num/den + a/b = (num * b + a * den) / (den * b)
            num, den = num * b + a * den, den * b
            g = gcd(abs(num), den)  # reduce at once to keep the numbers small
            num, den = num // g, den // g
        return f"{num}/{den}"
