class Solution:
    def findLatestStep(self, arr: List[int], m: int) -> int:
        n = len(arr)
        length = [0] * (n + 2)  # length[i]: length of the run of ones that has i as one of its ends
        groups_of_m = 0
        last = -1
        for step, i in enumerate(arr, 1):
            left, right = length[i - 1], length[i + 1]
            groups_of_m -= (left == m) + (right == m)  # those runs are about to grow
            total = left + 1 + right
            length[i - left] = length[i + right] = total  # only the two ends need the new length
            groups_of_m += total == m
            if groups_of_m:
                last = step
        return last
