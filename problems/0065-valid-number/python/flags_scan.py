class Solution:
    def isNumber(self, s: str) -> bool:
        digit = dot = exp = False  # digit: a digit was seen in the current part (base, or exponent)
        for i, c in enumerate(s):
            if c.isdigit():
                digit = True
            elif c in "+-":
                # a sign is legal only at the very start or right after the exponent letter
                if i > 0 and s[i - 1] not in "eE":
                    return False
            elif c == ".":
                if dot or exp:
                    return False  # one dot, and none in the exponent
                dot = True
            elif c in "eE":
                if exp or not digit:
                    return False  # one exponent, and the base needs a digit
                exp = True
                digit = False  # the exponent needs its own digit
            else:
                return False
        return digit
