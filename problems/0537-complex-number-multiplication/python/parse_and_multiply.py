class Solution:
    def complexNumberMultiply(self, num1: str, num2: str) -> str:
        def parse(s: str) -> Tuple[int, int]:
            """ "a+bi" -> (a, b); a and b may be negative."""
            real, imag = s[:-1].split("+")  # drop the trailing 'i'; the only '+' is the separator
            return int(real), int(imag)

        a, b = parse(num1)
        c, d = parse(num2)
        # (a + bi)(c + di) = (ac - bd) + (ad + bc)i, because i * i = -1
        return f"{a * c - b * d}+{a * d + b * c}i"
