class Solution:
    def letterCasePermutation(self, s: str) -> List[str]:
        res = []
        chars = list(s)

        def build(i: int) -> None:
            if i == len(chars):
                res.append("".join(chars))
                return
            if chars[i].isalpha():
                chars[i] = chars[i].lower()
                build(i + 1)
                chars[i] = chars[i].upper()
                build(i + 1)
            else:
                build(i + 1)  # a digit: nothing to choose

        build(0)
        return res
