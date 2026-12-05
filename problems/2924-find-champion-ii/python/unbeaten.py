class Solution:
    def findChampion(self, n: int, edges: List[List[int]]) -> int:
        beaten = {b for _, b in edges}  # a -> b: a is stronger than b
        unbeaten = [i for i in range(n) if i not in beaten]
        return unbeaten[0] if len(unbeaten) == 1 else -1  # two unbeaten teams: no single champion
