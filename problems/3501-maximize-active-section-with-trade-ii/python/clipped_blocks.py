class Solution:
    def maxActiveSectionsAfterTrade(self, s: str, queries: List[List[int]]) -> List[int]:
        ones = s.count("1")
        blocks = []  # 0 blocks: (start, end)
        pos = 0
        for c, g in groupby(s):
            length = len(list(g))
            if c == "0":
                blocks.append((pos, pos + length - 1))
            pos += length
        starts = [a for a, _ in blocks]
        ends = [b for _, b in blocks]
        size = [b - a + 1 for a, b in blocks]
        pair = [size[t] + size[t + 1] for t in range(len(blocks) - 1)]  # two neighbouring blocks
        table = [pair]  # sparse table for range maximum
        step = 1
        while 2 * step <= len(pair):
            prev = table[-1]
            table.append([max(prev[i], prev[i + step]) for i in range(len(prev) - step)])
            step *= 2

        def best_pair(lo: int, hi: int) -> int:
            lvl = (hi - lo + 1).bit_length() - 1
            return max(table[lvl][lo], table[lvl][hi - (1 << lvl) + 1])

        res = []
        for l, r in queries:
            a = bisect_left(ends, l)  # first 0 block that reaches into the range
            b = bisect_right(starts, r) - 1  # last one
            gain = 0
            if a < len(blocks) and b >= 0 and b > a:
                clip_a = ends[a] - max(starts[a], l) + 1  # cut at the left end
                clip_b = min(ends[b], r) - starts[b] + 1  # cut at the right end
                if b == a + 1:
                    gain = clip_a + clip_b
                else:
                    gain = max(clip_a + size[a + 1], size[b - 1] + clip_b)
                    if a + 1 <= b - 2:  # whole pairs strictly inside
                        gain = max(gain, best_pair(a + 1, b - 2))
            res.append(ones + gain)
        return res
