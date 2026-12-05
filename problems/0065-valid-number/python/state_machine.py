class Solution:
    # states: start, sign, int (integer digits), int_dot ("12."), dot ("."), frac (fraction digits),
    #         exp (exponent letter), exp_sign, exp_int (exponent digits)
    NEXT = {
        "start": {"digit": "int", "sign": "sign", "dot": "dot"},
        "sign": {"digit": "int", "dot": "dot"},
        "int": {"digit": "int", "dot": "int_dot", "e": "exp"},
        "int_dot": {"digit": "frac", "e": "exp"},
        "dot": {"digit": "frac"},
        "frac": {"digit": "frac", "e": "exp"},
        "exp": {"digit": "exp_int", "sign": "exp_sign"},
        "exp_sign": {"digit": "exp_int"},
        "exp_int": {"digit": "exp_int"},
    }
    ACCEPT = {"int", "int_dot", "frac", "exp_int"}

    def isNumber(self, s: str) -> bool:
        state = "start"
        for c in s:
            kind = "digit" if c.isdigit() else "sign" if c in "+-" else "dot" if c == "." else "e" if c in "eE" else None
            state = self.NEXT[state].get(kind)
            if state is None:
                return False
        return state in self.ACCEPT
