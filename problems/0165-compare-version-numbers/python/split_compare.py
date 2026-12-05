class Solution:
    def compareVersion(self, version1: str, version2: str) -> int:
        a = [int(part) for part in version1.split(".")]  # int() ignores leading zeros
        b = [int(part) for part in version2.split(".")]
        for x, y in zip_longest(a, b, fillvalue=0):  # a missing revision counts as 0
            if x != y:
                return -1 if x < y else 1
        return 0
