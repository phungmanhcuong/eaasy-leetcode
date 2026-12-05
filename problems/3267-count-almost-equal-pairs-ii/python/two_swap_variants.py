class Solution:
    def countPairs(self, nums: List[int]) -> int:
        width = len(str(max(nums)))
        seen = Counter()  # earlier numbers, padded with leading zeros
        pairs = 0
        for x in nums:
            d = list(str(x).zfill(width))
            variants = {"".join(d)}
            for i in range(width):
                for j in range(i + 1, width):
                    d[i], d[j] = d[j], d[i]
                    variants.add("".join(d))  # one swap
                    for p in range(width):
                        for q in range(p + 1, width):
                            d[p], d[q] = d[q], d[p]
                            variants.add("".join(d))  # two swaps
                            d[p], d[q] = d[q], d[p]
                    d[i], d[j] = d[j], d[i]
            pairs += sum(seen[v] for v in variants)
            seen["".join(d)] += 1
        return pairs
