class Solution:
    def countWinningSequences(self, s: str) -> int:
        mod = 1_000_000_007
        beats = {("F", "E"), ("W", "F"), ("E", "W")}  # (winner, loser)
        ways = {}  # (Bob's last move, Bob's points - Alice's points) -> count
        for i, a in enumerate(s):
            nxt = Counter()
            for b in "FWE":  # Bob's move this round
                delta = ((b, a) in beats) - ((a, b) in beats)
                if i == 0:
                    nxt[(b, delta)] += 1
                    continue
                for (last, d), c in ways.items():
                    if last != b:  # Bob never plays the same creature twice in a row
                        nxt[(b, d + delta)] = (nxt[(b, d + delta)] + c) % mod
            ways = nxt
        return sum(c for (_, d), c in ways.items() if d > 0) % mod  # Bob strictly ahead
