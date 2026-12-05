class Solution:
    def rearrangeBarcodes(self, barcodes: List[int]) -> List[int]:
        n = len(barcodes)
        # all copies of each value side by side, the most frequent value first
        ordered = [value for value, count in Counter(barcodes).most_common() for _ in range(count)]
        res = [0] * n
        res[::2] = ordered[: (n + 1) // 2]  # indices 0, 2, 4, ...
        res[1::2] = ordered[(n + 1) // 2 :]  # then 1, 3, 5, ...
        return res
