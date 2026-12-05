class Solution:
    def calculate(self, s: str) -> int:
        result = 0  # sum of all terms that are finished
        term = 0  # the current term (a product/quotient), with its sign
        number = 0
        op = "+"  # the operator in front of the number being read
        for c in s + "+":  # a final '+' flushes the last number
            if c == " ":
                continue
            if c.isdigit():
                number = number * 10 + int(c)
                continue
            # c is an operator: the number before it is complete, apply the operator that preceded it
            if op == "+":
                result += term  # the previous term is finished
                term = number
            elif op == "-":
                result += term
                term = -number
            elif op == "*":
                term *= number
            else:
                term = int(term / number)  # truncate towards zero; exact here, values stay far below 2^53
            op = c
            number = 0
        return result + term
