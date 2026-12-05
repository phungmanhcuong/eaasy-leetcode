class Solution:
    def getMinSwaps(self, num: str, k: int) -> int:
        def next_permutation(a: List[str]) -> None:
            i = len(a) - 2
            while a[i] >= a[i + 1]:
                i -= 1
            j = len(a) - 1
            while a[j] <= a[i]:
                j -= 1
            a[i], a[j] = a[j], a[i]
            a[i + 1 :] = reversed(a[i + 1 :])

        target = list(num)
        for _ in range(k):
            next_permutation(target)
        cur = list(num)
        swaps = 0
        for i in range(len(cur)):
            j = cur.index(target[i], i)  # the nearest copy of the digit needed at position i
            swaps += j - i  # move it left one neighbour swap at a time
            cur[i : j + 1] = [cur[j]] + cur[i:j]
        return swaps
