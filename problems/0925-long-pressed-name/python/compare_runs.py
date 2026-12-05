class Solution:
    def isLongPressedName(self, name: str, typed: str) -> bool:
        runs_name = [(c, len(list(g))) for c, g in groupby(name)]
        runs_typed = [(c, len(list(g))) for c, g in groupby(typed)]
        if len(runs_name) != len(runs_typed):
            return False
        # the same letters in the same order, each typed run at least as long
        return all(a == b and m <= n for (a, m), (b, n) in zip(runs_name, runs_typed))
