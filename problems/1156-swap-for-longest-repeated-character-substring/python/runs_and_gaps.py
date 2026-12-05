class Solution:
    def maxRepOpt1(self, text: str) -> int:
        total = Counter(text)
        runs = [(letter, len(list(group))) for letter, group in groupby(text)]
        best = 0
        for r, (letter, length) in enumerate(runs):
            # lengthen the run by swapping in one more copy, if the letter has one elsewhere
            best = max(best, min(length + 1, total[letter]))
            if r + 2 < len(runs) and runs[r + 1][1] == 1 and runs[r + 2][0] == letter:
                # bridge the single character between two runs of the same letter;
                # if no third copy exists, the bridge is taken from the end of one of the runs
                best = max(best, min(length + runs[r + 2][1] + 1, total[letter]))
        return best
