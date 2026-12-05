class Solution:
    def sortArray(self, nums: List[int]) -> List[int]:
        a = nums[:]
        n = len(a)

        def sift_down(i: int, size: int) -> None:
            while True:
                largest = i
                left, right = 2 * i + 1, 2 * i + 2
                if left < size and a[left] > a[largest]:
                    largest = left
                if right < size and a[right] > a[largest]:
                    largest = right
                if largest == i:
                    return
                a[i], a[largest] = a[largest], a[i]
                i = largest

        for i in range(n // 2 - 1, -1, -1):
            sift_down(i, n)  # build a max-heap bottom-up
        for end in range(n - 1, 0, -1):
            a[0], a[end] = a[end], a[0]  # the maximum goes to its final position
            sift_down(0, end)  # restore the heap on the remaining prefix
        return a
