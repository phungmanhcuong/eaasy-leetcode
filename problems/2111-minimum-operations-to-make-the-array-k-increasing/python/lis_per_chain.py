class Solution:
    def kIncreasing(self, arr: List[int], k: int) -> int:
        changes = 0
        for s in range(k):
            chain = arr[s::k]
            tails = []  # tails[l]: the smallest end of a kept run of length l + 1
            for x in chain:
                i = bisect_right(tails, x)  # equal values may follow each other
                if i == len(tails):
                    tails.append(x)
                else:
                    tails[i] = x
            changes += len(chain) - len(tails)  # everything outside the longest kept run must change
        return changes
