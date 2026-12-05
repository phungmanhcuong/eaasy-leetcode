class Solution:
    def largestValsFromLabels(self, values: List[int], labels: List[int], numWanted: int, useLimit: int) -> int:
        used = Counter()  # label -> items taken with it
        total = taken = 0
        for value, label in sorted(zip(values, labels), reverse=True):  # most valuable first
            if taken == numWanted:
                break
            if used[label] < useLimit:
                used[label] += 1
                total += value
                taken += 1
        return total
