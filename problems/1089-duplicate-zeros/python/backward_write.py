class Solution:
    def duplicateZeros(self, arr: List[int]) -> None:
        n = len(arr)
        # element i moves to i + (zeros before it); go backwards so nothing is overwritten before it is read
        write = n + arr.count(0) - 1  # position in the imaginary, fully expanded array
        for read in range(n - 1, -1, -1):
            value = arr[read]
            if write < n:
                arr[write] = value
            write -= 1
            if value == 0:
                if write < n:
                    arr[write] = 0  # the duplicate
                write -= 1
