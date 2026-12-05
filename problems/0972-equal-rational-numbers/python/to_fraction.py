class Solution:
    def isRationalEqual(self, s: str, t: str) -> bool:
        def to_fraction(text: str) -> Tuple[int, int]:
            """The exact value as (numerator, denominator) in lowest terms."""
            integer, _, rest = text.partition(".")
            non_repeating, _, repeating = rest.partition("(")
            repeating = repeating.rstrip(")")
            power = 10 ** len(non_repeating)
            num = int(integer) * power + int(non_repeating or 0)  # integer + non_repeating / power
            den = power
            if repeating:
                nines = 10 ** len(repeating) - 1
                # + repeating / (power * nines): the block as a geometric series
                num = num * nines + int(repeating)
                den *= nines
            g = gcd(num, den)
            return num // g, den // g

        return to_fraction(s) == to_fraction(t)
