class Solution:
    def deserialize(self, s: str) -> NestedInteger:
        if s[0] != "[":
            return NestedInteger(int(s))  # a bare integer
        open_lists = []  # the enclosing lists, innermost last
        cur = None  # the list being filled
        start = 0  # where the current number began
        for i, c in enumerate(s):
            if c == "[":
                if cur is not None:
                    open_lists.append(cur)
                cur = NestedInteger()
                start = i + 1
            elif c in ",]":
                if i > start:  # a number ends here (not directly after ']' or '[')
                    cur.add(NestedInteger(int(s[start:i])))
                start = i + 1
                if c == "]" and open_lists:
                    outer = open_lists.pop()
                    outer.add(cur)  # the finished list becomes an element of the enclosing one
                    cur = outer
        return cur
