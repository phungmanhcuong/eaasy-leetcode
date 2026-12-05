class Solution:
    def ambiguousCoordinates(self, s: str) -> List[str]:
        def readings(d: str) -> List[str]:
            """Every valid way to write these digits as a number, with at most one decimal point."""
            out = []
            if len(d) == 1 or d[0] != "0":
                out.append(d)  # an integer: no leading zero unless it is exactly "0"
            for i in range(1, len(d)):
                whole, frac = d[:i], d[i:]
                # the whole part is "0" or has no leading zero; no trailing zero after the point
                if (len(whole) == 1 or whole[0] != "0") and frac[-1] != "0":
                    out.append(whole + "." + frac)
            return out

        digits = s[1:-1]
        return [f"({x}, {y})"
                for cut in range(1, len(digits))
                for x in readings(digits[:cut])
                for y in readings(digits[cut:])]
