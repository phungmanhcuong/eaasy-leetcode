class Solution:
    def totalFruit(self, fruits: List[int]) -> int:
        best = current = 0  # current: length of the window ending here with at most two types
        last = second_last = -1  # the type of the most recent tree, and the other type in the window
        last_run = 0  # length of the trailing run of `last`
        for f in fruits:
            if f == last or f == second_last:
                current += 1
            else:
                current = last_run + 1  # keep only the trailing run of the previous type, plus this tree
            if f == last:
                last_run += 1
            else:
                last_run = 1
                second_last, last = last, f
            best = max(best, current)
        return best
