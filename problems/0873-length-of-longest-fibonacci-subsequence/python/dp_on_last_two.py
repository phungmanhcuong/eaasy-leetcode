class Solution:
    def lenLongestFibSubseq(self, arr: List[int]) -> int:
        index_of = {x: i for i, x in enumerate(arr)}
        length = {}  # (j, k) -> longest Fibonacci-like subsequence ending with arr[j], arr[k]
        best = 0
        for k, z in enumerate(arr):
            for j in range(k):
                i = index_of.get(z - arr[j])  # the element that must come before arr[j]
                if i is not None and i < j:
                    cur = length.get((i, j), 2) + 1  # extend the chain ending with (i, j), or start one of 3
                    length[j, k] = cur
                    if cur > best:
                        best = cur
        return best
