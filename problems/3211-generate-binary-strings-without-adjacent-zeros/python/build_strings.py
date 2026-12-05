class Solution:
    def validStrings(self, n: int) -> List[str]:
        res = []

        def build(s: str) -> None:
            if len(s) == n:
                res.append(s)
                return
            if not s or s[-1] == "1":  # no two 0s in a row
                build(s + "0")
            build(s + "1")

        build("")
        return res
