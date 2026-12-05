class Solution:
    def threeEqualParts(self, arr: List[int]) -> List[int]:
        n = len(arr)
        positions = [i for i, b in enumerate(arr) if b]  # indices of the ones
        if len(positions) % 3:
            return [-1, -1]
        if not positions:
            return [0, n - 1]  # every part is zero
        k = len(positions) // 3
        # the first 1 of each part: the 1st, (k+1)-th and (2k+1)-th one
        first, second, third = positions[0], positions[k], positions[2 * k]
        # the third part runs to the end of the array: the other two must repeat it bit by bit
        while third < n and arr[first] == arr[second] == arr[third]:
            first += 1
            second += 1
            third += 1
        if third < n:
            return [-1, -1]
        return [first - 1, second]  # the first part ends before `first`, the third starts at `second`
