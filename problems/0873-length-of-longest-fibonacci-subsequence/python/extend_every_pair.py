class Solution:
    def lenLongestFibSubseq(self, arr: List[int]) -> int:
        values = set(arr)
        best = 0
        for i in range(len(arr)):
            for j in range(i + 1, len(arr)):
                a, b = arr[i], arr[j]
                length = 2
                while a + b in values:  # the first two terms determine all the others
                    a, b = b, a + b
                    length += 1
                if length >= 3:
                    best = max(best, length)
        return best
