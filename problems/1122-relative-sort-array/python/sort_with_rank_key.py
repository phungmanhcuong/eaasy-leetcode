class Solution:
    def relativeSortArray(self, arr1: List[int], arr2: List[int]) -> List[int]:
        rank = {x: i for i, x in enumerate(arr2)}
        last = len(arr2)  # rank of every value that is not in arr2
        return sorted(arr1, key=lambda x: (rank.get(x, last), x))
