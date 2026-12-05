class Solution:
    def sampleStats(self, count: List[int]) -> List[float]:
        present = [v for v, c in enumerate(count) if c]
        total = sum(count)
        mean = sum(v * c for v, c in enumerate(count)) / total
        mode = max(range(len(count)), key=count.__getitem__)  # the mode is unique
        # the median is the average of the samples with ranks (total + 1) // 2 and (total + 2) // 2 (1-based)
        rank_a, rank_b = (total + 1) // 2, (total + 2) // 2
        value_a = value_b = -1
        seen = 0
        for v, c in enumerate(count):
            seen += c
            if value_a < 0 and seen >= rank_a:
                value_a = v
            if value_b < 0 and seen >= rank_b:
                value_b = v
        return [float(present[0]), float(present[-1]), mean, (value_a + value_b) / 2, float(mode)]
