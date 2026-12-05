class Solution:
    def prevPermOpt1(self, arr: List[int]) -> List[int]:
        a = arr[:]
        n = len(a)
        i = n - 2
        while i >= 0 and a[i] <= a[i + 1]:
            i -= 1  # the suffix from i + 1 is non-decreasing: it cannot be made smaller by itself
        if i < 0:
            return a  # the whole array is non-decreasing: already the smallest arrangement
        j = n - 1
        while a[j] >= a[i]:
            j -= 1  # the largest value below a[i] is the last such element of the sorted suffix
        while a[j - 1] == a[j]:
            j -= 1  # among equal values take the leftmost: the larger a[i] lands as far left as possible
        a[i], a[j] = a[j], a[i]
        return a
