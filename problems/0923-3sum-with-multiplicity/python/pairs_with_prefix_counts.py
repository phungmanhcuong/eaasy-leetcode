class Solution:
    def threeSumMulti(self, arr: List[int], target: int) -> int:
        before = [0] * 101  # how often each value occurs at indices smaller than j
        total = 0
        for j, y in enumerate(arr):
            for k in range(j + 1, len(arr)):
                need = target - y - arr[k]
                if 0 <= need <= 100:
                    total += before[need]  # every earlier index i with that value forms a triple i < j < k
            before[y] += 1
        return total % 1_000_000_007
