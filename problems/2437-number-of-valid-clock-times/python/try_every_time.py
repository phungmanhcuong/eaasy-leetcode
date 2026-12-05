class Solution:
    def countTime(self, time: str) -> int:
        times = (f"{h:02d}:{m:02d}" for h in range(24) for m in range(60))
        return sum(all(p in ("?", c) for p, c in zip(time, t)) for t in times)  # '?' matches any digit
