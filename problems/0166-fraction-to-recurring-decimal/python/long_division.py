class Solution:
    def fractionToDecimal(self, numerator: int, denominator: int) -> str:
        if numerator == 0:
            return "0"
        res = []
        if (numerator < 0) != (denominator < 0):
            res.append("-")
        num, den = abs(numerator), abs(denominator)
        quotient, rem = divmod(num, den)
        res.append(str(quotient))
        if rem == 0:
            return "".join(res)
        res.append(".")
        seen_at = {}  # remainder -> index in res of the digit it produced
        while rem:
            if rem in seen_at:
                res.insert(seen_at[rem], "(")  # the digits from here on repeat for ever
                res.append(")")
                break
            seen_at[rem] = len(res)
            digit, rem = divmod(rem * 10, den)  # bring down a zero
            res.append(str(digit))
        return "".join(res)
