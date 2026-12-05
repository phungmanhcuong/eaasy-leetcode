class Solution:
    def calculate(self, s: str) -> int:
        stack = []  # the signed terms; their sum is the answer
        number = 0
        op = "+"
        for c in s + "+":
            if c == " ":
                continue
            if c.isdigit():
                number = number * 10 + int(c)
                continue
            if op == "+":
                stack.append(number)
            elif op == "-":
                stack.append(-number)
            elif op == "*":
                stack.append(stack.pop() * number)  # binds tighter: combine with the last term
            else:
                stack.append(int(stack.pop() / number))  # truncate towards zero
            op = c
            number = 0
        return sum(stack)
