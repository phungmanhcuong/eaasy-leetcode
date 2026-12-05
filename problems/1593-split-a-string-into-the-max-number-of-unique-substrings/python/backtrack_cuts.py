class Solution:
    def maxUniqueSplit(self, s: str) -> int:
        used = set()
        best = 0

        def cut(start: int) -> None:
            nonlocal best
            if len(used) + (len(s) - start) <= best:
                return  # even one piece per remaining letter cannot beat the best
            if start == len(s):
                best = len(used)
                return
            for end in range(start + 1, len(s) + 1):
                piece = s[start:end]
                if piece not in used:  # only pieces not used yet
                    used.add(piece)
                    cut(end)
                    used.remove(piece)  # undo, try a longer piece

        cut(0)
        return best
