class Solution:
    def restoreString(self, s: str, indices: List[int]) -> str:
        res = [""] * len(s)
        for ch, i in zip(s, indices):
            res[i] = ch  # this character moves to position i
        return "".join(res)
