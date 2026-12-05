class Solution:
    def frequencySort(self, s: str) -> str:
        # most_common() lists the distinct characters by decreasing count
        return "".join(c * f for c, f in Counter(s).most_common())
