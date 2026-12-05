class Solution:
    def countTriplets(self, arr: List[int]) -> int:
        total = 0
        for i in range(len(arr)):
            x = 0
            for k in range(i, len(arr)):
                x ^= arr[k]
                if x == 0:
                    total += k - i  # j can be any of i + 1 .. k
        return total
