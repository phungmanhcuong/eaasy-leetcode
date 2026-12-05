class Solution:
    # next state for (state, kind of character)
    TABLE = {
        "start": {"space": "start", "sign": "signed", "digit": "number", "other": "end"},
        "signed": {"space": "end", "sign": "end", "digit": "number", "other": "end"},
        "number": {"space": "end", "sign": "end", "digit": "number", "other": "end"},
    }

    def myAtoi(self, s: str) -> int:
        state = "start"
        negative = False
        res = 0
        for c in s:
            kind = "space" if c == " " else "sign" if c in "+-" else "digit" if "0" <= c <= "9" else "other"
            state = self.TABLE[state][kind]
            if state == "end":
                break
            if state == "signed":
                negative = c == "-"
            elif state == "number":
                res = min(res * 10 + int(c), 2**31)  # cap at 2^31: enough to clamp both ways
        return -res if negative else min(res, 2**31 - 1)
