class Solution:
    def minRemoveToMakeValid(self, s: str) -> str:
        first = []
        balance = 0
        for c in s:  # left to right: drop ')' that close nothing
            if c == ")":
                if balance == 0:
                    continue
                balance -= 1
            elif c == "(":
                balance += 1
            first.append(c)
        out = []
        for c in reversed(first):  # right to left: drop the last `balance` '('
            if c == "(" and balance > 0:
                balance -= 1
                continue
            out.append(c)
        return "".join(reversed(out))
