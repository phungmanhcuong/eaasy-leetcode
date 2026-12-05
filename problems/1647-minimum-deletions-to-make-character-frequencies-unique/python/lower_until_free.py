class Solution:
    def minDeletions(self, s: str) -> int:
        deletions = 0
        allowed = inf  # the next count must be below the previous one
        for c in sorted(Counter(s).values(), reverse=True):
            keep = min(c, allowed)
            deletions += c - keep
            allowed = max(0, keep - 1)  # 0 means the letter disappears, which is allowed for many letters
        return deletions
