class Solution:
    def clumsy(self, n: int) -> int:
        terms = [n]  # the additive terms; their sum is the result
        op = 0  # 0: *, 1: /, 2: +, 3: -   in rotation
        for x in range(n - 1, 0, -1):
            if op == 0:
                terms[-1] *= x
            elif op == 1:
                terms[-1] = int(terms[-1] / x)  # truncate toward zero (the top term may be negative)
            elif op == 2:
                terms.append(x)
            else:
                terms.append(-x)  # a new term with a minus sign; later * and / act on it
            op = (op + 1) % 4
        return sum(terms)
