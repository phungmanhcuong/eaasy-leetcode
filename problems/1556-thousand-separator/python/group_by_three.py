class Solution:
    def thousandSeparator(self, n: int) -> str:
        s = str(n)
        out = []
        for i, ch in enumerate(s):
            if i and (len(s) - i) % 3 == 0:
                out.append(".")  # a full group of three digits follows
            out.append(ch)
        return "".join(out)
