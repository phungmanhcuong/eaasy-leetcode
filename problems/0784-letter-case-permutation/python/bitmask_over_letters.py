class Solution:
    def letterCasePermutation(self, s: str) -> List[str]:
        letters = [i for i, c in enumerate(s) if c.isalpha()]  # positions that hold a letter
        res = []
        for mask in range(1 << len(letters)):
            chars = list(s.lower())
            for b, pos in enumerate(letters):
                if mask >> b & 1:
                    chars[pos] = chars[pos].upper()  # bit b set: letter b is upper case
            res.append("".join(chars))
        return res
