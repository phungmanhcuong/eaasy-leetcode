class Solution:
    def numOfSubarrays(self, arr: List[int], k: int, threshold: int) -> int:
        need = k * threshold  # compare sums instead of averages: no division
        window = sum(arr[:k])
        count = int(window >= need)
        for i in range(k, len(arr)):
            window += arr[i] - arr[i - k]  # one element in, one out
            count += window >= need
        return count
