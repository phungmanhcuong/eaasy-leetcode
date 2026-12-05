class Solution:
    def findArray(self, pref: List[int]) -> List[int]:
        return [pref[0]] + [a ^ b for a, b in zip(pref, pref[1:])]  # XOR undoes itself
