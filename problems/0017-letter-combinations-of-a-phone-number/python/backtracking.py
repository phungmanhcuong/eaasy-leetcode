class Solution:
    LETTERS = {"2": "abc", "3": "def", "4": "ghi", "5": "jkl", "6": "mno", "7": "pqrs", "8": "tuv", "9": "wxyz"}

    def letterCombinations(self, digits: str) -> List[str]:
        res = []
        cur = []

        def build(pos: int) -> None:
            if pos == len(digits):
                res.append("".join(cur))
                return
            for c in self.LETTERS[digits[pos]]:
                cur.append(c)  # choose
                build(pos + 1)  # explore
                cur.pop()  # undo

        if digits:
            build(0)
        return res
