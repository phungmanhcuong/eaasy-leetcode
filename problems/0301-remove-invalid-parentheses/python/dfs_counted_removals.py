class Solution:
    def removeInvalidParentheses(self, s: str) -> List[str]:
        # how many '(' and ')' cannot be matched: exactly these many must be removed
        extra_open = extra_close = 0
        for c in s:
            if c == "(":
                extra_open += 1
            elif c == ")":
                if extra_open:
                    extra_open -= 1
                else:
                    extra_close += 1
        res = set()
        cur = []

        def build(pos: int, depth: int, remove_open: int, remove_close: int) -> None:
            """depth: openers minus closers in the text kept so far."""
            if pos == len(s):
                if depth == 0 and remove_open == 0 and remove_close == 0:
                    res.add("".join(cur))
                return
            c = s[pos]
            if c == "(":
                if remove_open:
                    build(pos + 1, depth, remove_open - 1, remove_close)  # remove it
                cur.append(c)
                build(pos + 1, depth + 1, remove_open, remove_close)  # keep it
                cur.pop()
            elif c == ")":
                if remove_close:
                    build(pos + 1, depth, remove_open, remove_close - 1)  # remove it
                if depth > 0:  # keeping a closer is only possible when something is open
                    cur.append(c)
                    build(pos + 1, depth - 1, remove_open, remove_close)
                    cur.pop()
            else:
                cur.append(c)  # letters are always kept
                build(pos + 1, depth, remove_open, remove_close)
                cur.pop()

        build(0, 0, extra_open, extra_close)
        return list(res)
