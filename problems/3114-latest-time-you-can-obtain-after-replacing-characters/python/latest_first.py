class Solution:
    def findLatestTime(self, s: str) -> str:
        for h in range(11, -1, -1):
            for m in range(59, -1, -1):
                t = f"{h:02d}:{m:02d}"
                if all(a == "?" or a == b for a, b in zip(s, t)):
                    return t  # the latest time that fits
        return ""
