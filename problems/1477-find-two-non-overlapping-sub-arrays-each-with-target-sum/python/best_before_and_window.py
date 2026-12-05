class Solution:
    def minSumOfLengths(self, arr: List[int], target: int) -> int:
        best_up_to = [inf] * len(arr)  # shortest good subarray that ends at index i or earlier
        left = total = 0
        answer = inf
        for right, x in enumerate(arr):
            total += x
            while total > target:  # all numbers are positive, so shrinking always lowers the sum
                total -= arr[left]
                left += 1
            shortest = best_up_to[right - 1] if right else inf
            if total == target:
                length = right - left + 1
                if left:
                    answer = min(answer, length + best_up_to[left - 1])  # pair with one ending before `left`
                shortest = min(shortest, length)
            best_up_to[right] = shortest
        return -1 if answer == inf else answer
