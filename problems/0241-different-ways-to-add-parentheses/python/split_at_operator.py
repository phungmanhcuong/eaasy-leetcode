class Solution:
    @cache
    def diffWaysToCompute(self, expression: str) -> List[int]:
        res = []
        for i, c in enumerate(expression):
            if c not in "+-*":
                continue
            # take this operator as the LAST one applied: everything left of it and everything right of it
            for a in self.diffWaysToCompute(expression[:i]):
                for b in self.diffWaysToCompute(expression[i + 1:]):
                    res.append(a + b if c == "+" else a - b if c == "-" else a * b)
        return res or [int(expression)]  # no operator: a plain number
