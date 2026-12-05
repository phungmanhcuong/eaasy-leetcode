class Solution:
    def possibleStringCount(self, word: str, k: int) -> int:
        mod = 1_000_000_007
        runs = [len(list(g)) for _, g in groupby(word)]
        total = 1
        for length in runs:
            total = total * length % mod  # each run could have been 1..length long
        m = len(runs)
        if m >= k:
            return total  # every original has at least m >= k letters
        budget = k - 1 - m  # extra letters (beyond 1 per run) an original shorter than k can have
        ways = [1] + [0] * budget  # ways[e]: originals so far using e extra letters
        for length in runs:
            nxt, window = [0] * (budget + 1), 0
            for e in range(budget + 1):
                window += ways[e]
                if e - length >= 0:
                    window -= ways[e - length]  # this run adds 0..length-1 extra letters
                nxt[e] = window % mod
            ways = nxt
        return (total - sum(ways)) % mod
