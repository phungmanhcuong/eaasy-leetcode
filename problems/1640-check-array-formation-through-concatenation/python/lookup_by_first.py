class Solution:
    def canFormArray(self, arr: List[int], pieces: List[List[int]]) -> bool:
        by_first = {p[0]: p for p in pieces}  # numbers are all different
        i = 0
        while i < len(arr):
            p = by_first.get(arr[i])  # the only piece that can start here
            if p is None or arr[i : i + len(p)] != p:
                return False
            i += len(p)
        return True
