class Solution:
    def alphabetBoardPath(self, target: str) -> str:
        out = []
        r = c = 0
        for ch in target:
            nr, nc = divmod(ord(ch) - 97, 5)
            # leaving z: go up first; reaching z: go left first. The order U, L, D, R satisfies both.
            out.append("U" * (r - nr) + "L" * (c - nc) + "D" * (nr - r) + "R" * (nc - c) + "!")
            r, c = nr, nc
        return "".join(out)
