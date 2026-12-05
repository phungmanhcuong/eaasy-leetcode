class Solution:
    def strWithout3a3b(self, a: int, b: int) -> str:
        out = []
        while a or b:
            if len(out) >= 2 and out[-1] == out[-2]:
                write_a = out[-1] == "b"  # forced: a third equal letter is not allowed
            else:
                write_a = a >= b  # otherwise reduce the larger pile
            if write_a:
                out.append("a")
                a -= 1
            else:
                out.append("b")
                b -= 1
        return "".join(out)
