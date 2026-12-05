class Solution:
    def dieSimulator(self, n: int, rollMax: List[int]) -> int:
        mod = 1_000_000_007
        cur = {(f, 1): 1 for f in range(6)}  # (last face, run length) -> number of sequences
        for _ in range(n - 1):
            nxt = defaultdict(int)
            for (f, r), count in cur.items():
                for g in range(6):
                    if g != f:
                        nxt[g, 1] = (nxt[g, 1] + count) % mod  # a different face starts a new run
                    elif r + 1 <= rollMax[f]:
                        nxt[f, r + 1] = (nxt[f, r + 1] + count) % mod  # the run grows, if allowed
            cur = nxt
        return sum(cur.values()) % mod
