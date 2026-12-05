class Solution:
    def findLeastNumOfUniqueInts(self, arr: List[int], k: int) -> int:
        sizes = sorted(Counter(arr).values())  # rarest numbers first
        left = len(sizes)
        for s in sizes:
            if k < s:
                break  # cannot remove this whole group
            k -= s
            left -= 1
        return left
