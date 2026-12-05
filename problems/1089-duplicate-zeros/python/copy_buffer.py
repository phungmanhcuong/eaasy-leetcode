class Solution:
    def duplicateZeros(self, arr: List[int]) -> None:
        expanded = []
        for x in arr:
            expanded.append(x)
            if x == 0:
                expanded.append(0)
        arr[:] = expanded[: len(arr)]  # write back into the same list object
