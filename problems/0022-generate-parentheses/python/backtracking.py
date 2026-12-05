class Solution:
    def generateParenthesis(self, n: int) -> List[str]:
        res = []
        cur = []

        def build(open_count: int, close_count: int) -> None:
            if len(cur) == 2 * n:
                res.append("".join(cur))
                return
            if open_count < n:  # an opener is allowed while some are left
                cur.append("(")
                build(open_count + 1, close_count)
                cur.pop()
            if close_count < open_count:  # a closer is allowed only when something is open
                cur.append(")")
                build(open_count, close_count + 1)
                cur.pop()

        build(0, 0)
        return res
