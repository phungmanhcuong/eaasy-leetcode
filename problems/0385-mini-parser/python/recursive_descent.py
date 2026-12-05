class Solution:
    def deserialize(self, s: str) -> NestedInteger:
        pos = 0

        def parse() -> NestedInteger:
            """Parses one value (an integer or a whole list) starting at pos and leaves pos behind it."""
            nonlocal pos
            if s[pos] != "[":
                start = pos
                while pos < len(s) and (s[pos] == "-" or s[pos].isdigit()):
                    pos += 1
                return NestedInteger(int(s[start:pos]))
            pos += 1  # '['
            res = NestedInteger()
            while s[pos] != "]":
                res.add(parse())
                if s[pos] == ",":
                    pos += 1
            pos += 1  # ']'
            return res

        return parse()
