class Solution:
    def addOperators(self, num: str, target: int) -> List[str]:
        res = []
        parts = []  # the pieces of the expression so far

        def build(pos: int, value: int, last: int) -> None:
            """pos: next digit to use; value: value so far; last: the last term (signed), for a following '*'."""
            if pos == len(num):
                if value == target:
                    res.append("".join(parts))
                return
            for end in range(pos + 1, len(num) + 1):
                if end > pos + 1 and num[pos] == "0":
                    break  # an operand with several digits may not start with 0
                text = num[pos:end]
                operand = int(text)
                if pos == 0:
                    parts.append(text)  # the first operand has no operator in front
                    build(end, operand, operand)
                    parts.pop()
                    continue
                parts.append("+" + text)
                build(end, value + operand, operand)
                parts[-1] = "-" + text
                build(end, value - operand, -operand)
                parts[-1] = "*" + text
                # '*' binds tighter: take the last term back out and put (last * operand) in its place
                build(end, value - last + last * operand, last * operand)
                parts.pop()

        build(0, 0, 0)
        return res
