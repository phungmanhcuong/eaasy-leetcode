class Solution:
    def minStickers(self, stickers: List[str], target: str) -> int:
        t = len(target)
        full = (1 << t) - 1
        counts = [Counter(s) for s in stickers]
        dp = [inf] * (1 << t)  # dp[mask]: fewest stickers that cover the target positions in mask
        dp[0] = 0
        for mask in range(full):  # a sticker only adds positions: masks are met in increasing order
            if dp[mask] == inf:
                continue
            for count in counts:
                have = dict(count)
                nxt = mask
                for i, c in enumerate(target):  # use the sticker's letters on positions not yet covered
                    if not nxt >> i & 1 and have.get(c, 0) > 0:
                        have[c] -= 1
                        nxt |= 1 << i
                if dp[mask] + 1 < dp[nxt]:
                    dp[nxt] = dp[mask] + 1
        return -1 if dp[full] == inf else dp[full]
