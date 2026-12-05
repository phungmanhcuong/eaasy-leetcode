class Solution:
    def pancakeSort(self, arr: List[int]) -> List[int]:
        a = arr[:]
        flips = []
        for size in range(len(a), 1, -1):
            at = a.index(size)  # the values are 1..n: the largest unsorted value is `size`
            if at == size - 1:
                continue  # already in place
            if at > 0:
                a[: at + 1] = a[at::-1]  # bring it to the front
                flips.append(at + 1)
            a[:size] = a[size - 1 :: -1]  # send it to position size - 1
            flips.append(size)
        return flips
