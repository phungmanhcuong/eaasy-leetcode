class Solution:
    def minOperationsToFlip(self, expression: str) -> int:
        values = []  # (value, cost to flip it)
        ops = []

        def combine() -> None:
            """If an operator is waiting with two values ready, apply it (left to right, no precedence)."""
            if not ops or ops[-1] == "(" or len(values) < 2:
                return
            op = ops.pop()
            (b, cb), (a, ca) = values.pop(), values.pop()
            if op == "&":
                if a and b:
                    values.append((1, min(ca, cb)))  # make either side 0
                elif not a and not b:
                    values.append((0, 1 + min(ca, cb)))  # change & to |, then make one side 1
                else:
                    values.append((0, 1))  # change & to |
            else:
                if not a and not b:
                    values.append((0, min(ca, cb)))  # make either side 1
                elif a and b:
                    values.append((1, 1 + min(ca, cb)))  # change | to &, then make one side 0
                else:
                    values.append((1, 1))  # change | to &

        for ch in expression:
            if ch in "(&|":
                ops.append(ch)
            elif ch == ")":
                ops.pop()  # the '(' : the bracket's value is already a single item
                combine()
            else:
                values.append((int(ch), 1))  # flipping a digit costs 1
                combine()
        return values[-1][1]
