class Solution:
    def lastNonEmptyString(self, s: str) -> str:
        count = Counter(s)
        last = {c: i for i, c in enumerate(s)}  # index of each letter's last copy
        top = max(count.values())
        # the last copies of the most frequent letters survive the final round
        return "".join(c for i, c in enumerate(s) if count[c] == top and last[c] == i)
