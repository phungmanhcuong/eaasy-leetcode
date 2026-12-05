class Solution:
    def twoSum(self, numbers: List[int], target: int) -> List[int]:
        n = len(numbers)
        for i in range(n - 1):
            want = target - numbers[i]
            j = bisect_left(numbers, want, i + 1)  # the partner lies to the right of i
            if j < n and numbers[j] == want:
                return [i + 1, j + 1]
        return []
