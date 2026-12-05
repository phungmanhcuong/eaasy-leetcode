class Solution:
    def minSetSize(self, arr: List[int]) -> int:
        removed = chosen = 0
        for size in sorted(Counter(arr).values(), reverse=True):  # most frequent values remove the most
            removed += size
            chosen += 1
            if 2 * removed >= len(arr):
                break
        return chosen
