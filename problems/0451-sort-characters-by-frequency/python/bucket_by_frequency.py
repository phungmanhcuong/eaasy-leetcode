class Solution:
    def frequencySort(self, s: str) -> str:
        count = Counter(s)
        # bucket[f]: the characters that occur exactly f times; a frequency is at most len(s)
        bucket = [[] for _ in range(len(s) + 1)]
        for c, f in count.items():
            bucket[f].append(c)
        parts = []
        for f in range(len(s), 0, -1):
            for c in bucket[f]:
                parts.append(c * f)
        return "".join(parts)
