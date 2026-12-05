class Solution:
    def calculate(self, s: str) -> int:
        stack = []  # for each open parenthesis: (sum before it, sign in front of it)
        result = 0  # sum of the current parenthesis level so far
        sign = 1  # sign of the number or group that comes next
        number = 0
        for c in s:
            if c.isdigit():
                number = number * 10 + int(c)
            elif c in "+-":
                result += sign * number  # the number before this operator is complete
                number = 0
                sign = 1 if c == "+" else -1
            elif c == "(":
                stack.append((result, sign))  # save the outer state and start a fresh sum for the group
                result, sign = 0, 1
            elif c == ")":
                result += sign * number  # finish the group's last number
                number = 0
                before, group_sign = stack.pop()
                result = before + group_sign * result
        return result + sign * number
