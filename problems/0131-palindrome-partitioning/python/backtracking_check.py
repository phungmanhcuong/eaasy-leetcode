class Solution:
    def partition(self, s: str) -> List[List[str]]:
        res = []
        parts = []

        def build(start: int) -> None:
            if start == len(s):
                res.append(parts[:])
                return
            for end in range(start + 1, len(s) + 1):
                piece = s[start:end]
                if piece == piece[::-1]:
                    parts.append(piece)
                    build(end)
                    parts.pop()

        build(0)
        return res
