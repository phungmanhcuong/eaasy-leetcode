class Solution:
    def minimumBuckets(self, hamsters: str) -> int:
        s = list(hamsters)
        buckets = 0
        for i, c in enumerate(s):
            if c != "H" or (i > 0 and s[i - 1] == "B"):
                continue  # not a hamster, or already fed from the left
            if i + 1 < len(s) and s[i + 1] == ".":
                s[i + 1] = "B"  # the right side can also feed the next hamster
            elif i > 0 and s[i - 1] == ".":
                s[i - 1] = "B"
            else:
                return -1  # hamsters (or walls) on both sides
            buckets += 1
        return buckets
